package com.yunji.order.business;

import com.google.common.collect.Lists;
import com.yunji.base.bo.BelongAmountModifyBO;
import com.yunji.base.context.BaseCache;
import com.yunji.base.domain.BelongDO;
import com.yunji.base.dto.AgentDTO;
import com.yunji.base.service.BelongService;
import com.yunji.base.service.SiteService;
import com.yunji.common.base.BaseBusiness;
import com.yunji.common.constant.LogicCode;
import com.yunji.common.enums.business.StorageStatus;
import com.yunji.common.enums.business.TradeMode;
import com.yunji.common.enums.common.RoleTypes;
import com.yunji.common.model.domain.SiteDO;
import com.yunji.common.model.dto.LoginInfo;
import com.yunji.common.utils.DecimalUtils;
import com.yunji.common.utils.TimeUtils;
import com.yunji.common.utils.bean.BeanUtils;
import com.yunji.common.utils.uuid.UUIDUtils;
import com.yunji.order.bo.*;
import com.yunji.order.business.remote.WechatPayable;
import com.yunji.order.consumer.OrderConsumer;
import com.yunji.order.domain.OrderDO;
import com.yunji.order.domain.RefundDO;
import com.yunji.order.domain.TradeDO;
import com.yunji.order.dto.RefundDTO;
import com.yunji.order.dto.RefundPageDTO;
import com.yunji.order.dto.RefundParam;
import com.yunji.order.emuns.OrderStatus;
import com.yunji.order.emuns.PayTypes;
import com.yunji.order.emuns.TradeStatus;
import com.yunji.order.emuns.TradeTypes;
import com.yunji.order.service.OrderService;
import com.yunji.order.service.RefundService;
import com.yunji.order.service.TradeService;
import com.yunji.order.vo.RefundVO;
import com.yunji.order.wechat.WechatRefund;
import com.yunji.storage.domain.StockDO;
import com.yunji.storage.domain.StorageTicketDO;
import com.yunji.storage.enums.StorageBusinessType;
import com.yunji.system.service.TokenService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.Assert;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.util.*;

/**
 * @Package com.yunji.order.business
 * FileName:	RefundBusiness.java
 * Copyright:	Copyright © 2024 云集互联 All Rights Reserved
 * Company:		云集互联
 * @version: 1.0
 * @since: JDK 1.8.0_202
 * Create at:   2024-04-21 21:26:56
 * Description:
 * 订单退款业务处理
 * Modification History:
 * Author					Date					Version         Description
 * -------------------------------------------------------------------------------------
 * xiaozhang0803@163.com	2024-04-21 21:26:56     1.0             1.0 Version
 */
@Component
public class RefundBusiness extends BaseBusiness {
    @Resource
    SiteService siteService;

    @Resource
    OrderService orderService;

    @Resource
    TradeService tradeService;

    @Resource
    private RefundService refundService;

    @Resource
    private TokenService tokenService;

    @Resource
    private WechatPayable wechatPayable;

    @Value("${wechat.callback.refund:xxx}")
    private String noticeURLRefund;

    @Resource
    private OrderConsumer orderConsumer;

    @Resource
    private BelongService belongService;

    private static final Map<Integer, Integer> TRADE_TYPES = new HashMap<>();

    static {
        TRADE_TYPES.put(TradeTypes.AGENT_COSTING.getCode(), TradeTypes.AGENT_COSTING_REFUND.getCode());
        TRADE_TYPES.put(TradeTypes.PROFIT_SHARING.getCode(), TradeTypes.PROFIT_SHARING_REFUND.getCode());
        TRADE_TYPES.put(TradeTypes.PRODUCT_PROFIT.getCode(), TradeTypes.PRODUCT_PROFIT_REFUND.getCode());
        TRADE_TYPES.put(TradeTypes.MANAGER_SHARING.getCode(), TradeTypes.MANAGER_SHARING_REFUND.getCode());
    }

    /**
     * @Title createRefund
     * @Desc 申请退款
     * @Date 2024-04-16 13:58:40
     * @Param orderId 订单ID
     * @Param reason 退款原因
     */
    @Transactional
    public void createRefund(RefundDTO dto) {
        Long orderId = dto.getOrderId();
        String reason = dto.getReason();
        logs.info("【申请退款】订单ID:{},原因{}", orderId, reason);
        OrderDO order = orderService.getOrderById(orderId);
        logs.info("【申请退款】订单信息:{}", order);
        Assert.isTrue(BeanUtils.isNotNull(order), "未找到订单信息,申请失败");

        Integer orderStatus = order.getOrderStatus();
        String orderContent = OrderStatus.get(orderStatus);
        logs.info("【申请退款】订单状态={},{}", orderStatus, orderContent);

        String orderMessage = "交易未完成,申请失败";
        OrderStatus status = OrderStatus.getEnum(orderStatus);

        if (Objects.equals(OrderStatus.APPLY_REFUND, status) || Objects.equals(OrderStatus.ORDER_REFUND, status)) {
            orderMessage = "退款申请正在审核";
        } else if (Objects.equals(OrderStatus.REFUND_FINISH, status)) {
            orderMessage = "退款申请已完成,请查看账户";
        } else if (Objects.equals(OrderStatus.ORDER_CLOSED, status)) {
            orderMessage = "订单已关闭,申请失败";
        }

        Assert.isTrue(Objects.equals(OrderStatus.ORDER_FINISH.getCode(), orderStatus), orderMessage);

        logs.info("【申请退款】订单{}状态交易完成变更为申请退款", orderId);
        orderService.updateOrderStatus(new OrderModifyStatusBO(orderId, OrderStatus.APPLY_REFUND.getCode(), Lists.newArrayList(orderStatus)));

        RefundDO apply = refundService.getByOrderId(new GetOrderRefundBO(orderId, Lists.newArrayList(TradeStatus.APPLYING.getCode(), TradeStatus.DEPOSIT.getCode())));
        Assert.isTrue(BeanUtils.isNull(apply), "订单已申请退款");

        String refundCode = UUIDUtils.refundCode();
        logs.info("【申请退款】申请单号：{}", refundCode);

        RefundDO refund = new RefundDO();
        BeanUtils.clone(order, refund);
        refund.setRefundCode(refundCode);
        refund.setUserId(order.getMemberId());
        refund.setUserName(order.getMemberName());
        refund.setPhone(order.getMemberPhone());
        refund.setOpenId(order.getOpenId());
        refund.setApplyReason(reason);
        refund.setProductExists(dto.getProductExists());
        refund.setOpenStatus(dto.getOpenStatus());
        refund.setApplyTime(new Date());
        refund.setApplicantType(RoleTypes.USER.getCode());
        refund.setApplyStatus(TradeStatus.APPLYING.getCode());
        Assert.isTrue(refundService.createRefund(refund), "申请失败");

        OrderDO update = new OrderDO();
        update.setOrderId(order.getOrderId());
        update.setRefundId(refund.getRefundId());
        update.setRefundCode(refundCode);
        Assert.isTrue(orderService.updateOrder(update), "申请失败");
    }

    /**
     * @param refundCode 退款流水号
     * @return Refund 退款信息
     * @Title selectRefund
     * @Desc 获取退款申请信息
     * @Date 2024-04-25 11:34:19.742
     */
    public RefundDO selectRefund(String refundCode) {
        return refundService.selectRefund(refundCode);
    }

    /**
     * @param refund 退款信息
     * @Title updateRefund
     * @Desc 更新退款信息
     * @Date 2024-04-27 16:07:45.555
     */
    public void updateRefund(RefundDO refund) {
        Assert.isTrue(refundService.updateRefund(refund), "记录退款信息成功");
    }

    /**
     * @param refundId 退款申请ID
     * @Title closedRefund
     * @Desc 关闭退款申请
     * @Date 2024-04-28 20:35:46.788
     */
    @Transactional
    public void closedRefund(Long refundId) {
        RefundDO refund = refundService.selectRefund(refundId);
        Assert.isTrue(BeanUtils.isNotNull(refund), "未找到申请信息");

        Integer applyStatus = refund.getApplyStatus();
        String applyContent = TradeStatus.get(applyStatus);
        logs.info("【取消提现申请】申请状态={}:{}", refund, applyContent);
        Assert.isTrue(Objects.equals(TradeStatus.APPLYING.getCode(), applyStatus), "申请已受理,无法取消");

        RefundDO update = new RefundDO();
        update.setRefundId(refundId);
        update.setClosedTime(new Date());
        Assert.isTrue(refundService.updateRefund(update), "记录关闭信息失败");
        Assert.isTrue(refundService.updateRefund(refundId, TradeStatus.CLOSED.getCode(), TradeStatus.APPLYING.getCode()), "关闭申请失败");

        Long orderId = refund.getOrderId();
        OrderDO order = orderService.getOrderById(orderId);
        Assert.isTrue(BeanUtils.isNotNull(order), "未找到申请退款订单信息");

        Integer orderStatus = order.getOrderStatus();
        String orderContent = OrderStatus.get(orderStatus);
        logs.info("【取消提现申请】订单状态={}:{}", orderStatus, orderContent);
        Assert.isTrue(Objects.equals(OrderStatus.APPLY_REFUND.getCode(), orderStatus), "订单状态无法取消退款");
        Assert.isTrue(orderService.updateOrderStatus(new OrderModifyStatusBO(orderId, OrderStatus.ORDER_FINISH.getCode(),
                Lists.newArrayList(orderStatus))), "取消失败");

    }

    /**
     * @param param 过滤信息
     * @return List<Refund> 退款集合
     * @Title searchRefund
     * @Desc 申请退款订单列表
     * @Date 2024-04-23 18:08:04.374
     */
    public List<RefundVO> searchRefund(RefundPageDTO param) {
        return refundService.searchRefund(param);
    }


    /**
     * @Title auditRefund
     * @Desc 审核订单退款
     * @Date 2024-04-16 17:39:20
     * @Param orderId 订单ID
     * @Param status 退款状态
     * @Param tradeAmount 退款状态
     * @Param reason 退款状态
     * @Param backStock 返还库存
     */
    @Transactional
    public void auditRefund(Long orderId, Integer status, BigDecimal refundAmount, String reason, Integer backStock) {
        logs.info("【审核退款】退款订单ID:{}", orderId);
        OrderDO order = orderService.getOrderById(orderId);
        logs.info("【审核退款】退款订单信息:{}", order);
        Assert.isTrue(BeanUtils.isNotNull(order), "未找到订单信息");

        Long refundId = order.getRefundId();
        logs.info("【审核退款】订单退款申请ID:{}", refundId);
        RefundDO refund = refundService.selectRefund(refundId);
        logs.info("【审核退款】退款申请信息:{}", refund);
        Assert.isTrue(BeanUtils.isNotNull(refund), "未找到退款申请信息,审核失败");

        String content = TradeStatus.get(status);
        logs.info("【审核退款】审核状态={},{}", status, content);
        logs.info("【审核退款】退款金额:{}, 拒绝原因:{}", refundAmount, reason);

        Integer applyStatus = refund.getApplyStatus();
        String applyContent = TradeStatus.get(applyStatus);
        logs.info("【审核退款】退款申请状态={}:{}", applyStatus, applyContent);
        Assert.isTrue(Objects.equals(TradeStatus.APPLYING.getCode(), applyStatus), "申请已审核,请查看订单审核结果!");

        TradeDO param = new TradeDO();
        param.setOrderId(orderId);
        param.setTradeType(TradeTypes.PRODUCT_BUYING.getCode());

        TradeDO trade = tradeService.getTrade(new GetOrderTradeBO(orderId, TradeTypes.PRODUCT_BUYING.getCode()));
        Assert.isTrue(BeanUtils.isNotNull(trade), "未找到交易信息");

        RefundDO update = new RefundDO();
        update.setRefundId(refundId);
        LoginInfo info = tokenService.getUser();
        update.setAmount(refundAmount);
        update.setAuditor(info.getUserId());
        update.setAuditName(info.getNickname());
        update.setAuditTime(new Date());
        update.setAuditRemark(reason);
        Assert.isTrue(refundService.updateRefund(update), "记录退款申请信息失败");

        if (!Objects.equals(TradeStatus.DEPOSIT.getCode(), status)) {
            Assert.isTrue(refundService.updateRefund(refundId, TradeStatus.REJECTED.getCode(), TradeStatus.APPLYING.getCode()), "审核失败");
            Assert.isTrue(orderService.updateOrderStatus(new OrderModifyStatusBO(orderId, OrderStatus.ORDER_FINISH.getCode(),
                    Lists.newArrayList(OrderStatus.APPLY_REFUND.getCode()))), "审核失败");
            return;
        }

        handleRefund(refund, trade, refundAmount);

        if (Objects.equals(LogicCode.YES, backStock)) {
            Long productId = order.getProductId();
            Long belongId = order.getBelongId();

            Integer stockStatus = orderConsumer.selectStockStatus(belongId);

            if (Objects.equals(LogicCode.YES, stockStatus)) {
                List<StockDO> list = new ArrayList<>();
                StockDO stock = new StockDO();
                stock.setUsableStock(BigDecimal.ONE);
                stock.setAllStock(BigDecimal.ONE);
                stock.setFrozenStock(BigDecimal.ZERO);
                stock.setDisableStock(BigDecimal.ZERO);
                stock.setProductId(productId);
                stock.setBelongId(belongId);
                list.add(stock);
                orderConsumer.handleStock(list);

                StorageTicketDO ticket = new StorageTicketDO();
                ticket.setBusinessType(StorageBusinessType.SALES_BUSINESS.getCode());
                ticket.setBusinessCode(order.getOrderCode());
                ticket.setStorageStatus(StorageStatus.CANCEL_STORAGE.getCode());
                logs.info("【问题所在】{}", ticket);
                orderConsumer.updateStockTicketStatus(ticket);
            }
        }
//        BigDecimal actualAmount = trade.getAmount();
//        logs.info("【审核退款】购买交易金额{}元", actualAmount);
//        long wechatActual = DecimalUtils.multiply(actualAmount, new BigDecimal(100));
//        logs.info("【审核退款】微信购买金额{}分", wechatActual);
//
//        refundAmount = BeanUtils.isNull(refundAmount) ? actualAmount : refundAmount;
//        refund.setAmount(refundAmount);
//        logs.info("【审核退款】退款交易金额{}元", refundAmount);
//
//        Long wechatRefund = DecimalUtils.multiply(refundAmount, new BigDecimal(100));
//        logs.info("【审核退款】微信退款金额{}分", wechatRefund);
//
//        Payable payable = new Payable(trade.getTradeCode(), refund.getRefundCode(), noticeURLRefund, wechatActual, wechatRefund);
//        WechatRefund result = wechatPayable.tradeRefund(payable);
//        logs.info("【审核退款】微信响应信息:{}", result);
//
//        Assert.isTrue(BeanUtils.isNotNull(result), "微信退款失败,请联系管理员核对信息");
//        refund.setPayCode(result.getRefundId());
//
//        Assert.isTrue(refundService.updateRefund(refundId, TradeStatus.DEPOSIT.getCode(), TradeStatus.APPLYING.getCode()), "审核失败");
//        Assert.isTrue(orderService.updateOrder(orderId, OrderStatus.ORDER_REFUND.getCode(), OrderStatus.APPLY_REFUND.getCode()), "审核失败");
    }

    /**
     * @param orderId 订单ID
     * @Title operateRefund
     * @Desc 平台主动退款
     * @Date 2024-09-18 11:39:24.605
     */
    @Transactional
    public void operateRefund(Long orderId) {
        logs.info("【主动退款】订单ID:{}", orderId);
        OrderDO order = orderService.getOrderById(orderId);
        logs.info("【主动退款】订单信息:{}", order);
        Assert.isTrue(BeanUtils.isNotNull(order), "未找到订单信息,申请失败");

        Integer orderStatus = order.getOrderStatus();
        String orderContent = OrderStatus.get(orderStatus);
        logs.info("【主动退款】订单状态={},{}", orderStatus, orderContent);

        Assert.isTrue(Objects.equals(OrderStatus.ORDER_FINISH.getCode(), orderStatus), "当前订单状态不可退款");

        logs.info("【主动退款】订单{}状态交易完成变更为申请退款", orderId);
        orderService.updateOrderStatus(new OrderModifyStatusBO(orderId, OrderStatus.APPLY_REFUND.getCode(),
                Lists.newArrayList(orderStatus)));

        RefundDO apply = refundService.getByOrderId(new GetOrderRefundBO(orderId, Lists.newArrayList(TradeStatus.APPLYING.getCode(), TradeStatus.DEPOSIT.getCode())));
        Assert.isTrue(BeanUtils.isNull(apply), "订单已申请退款");

        BigDecimal actualAmount = order.getActualAmount();
        logs.info("【主动退款】退款金额：{}", actualAmount);

        String refundCode = UUIDUtils.refundCode();
        logs.info("【主动退款】申请单号：{}", refundCode);

        RefundDO refund = new RefundDO();
        BeanUtils.clone(order, refund);
        refund.setRefundCode(refundCode);
        refund.setUserId(order.getMemberId());
        refund.setUserName(order.getMemberName());
        refund.setPhone(order.getMemberPhone());
        refund.setOpenId(order.getOpenId());
        refund.setAmount(actualAmount);
        refund.setApplyTime(TimeUtils.getNowDate());
        refund.setApplicantType(RoleTypes.PLATE.getCode());
        refund.setApplyStatus(TradeStatus.APPLYING.getCode());
        LoginInfo info = tokenService.getUser();
        refund.setAuditor(info.getUserId());
        refund.setAuditName(info.getNickname());
        refund.setAuditTime(TimeUtils.getNowDate());
        Assert.isTrue(refundService.createRefund(refund), "申请失败");

        TradeDO trade = tradeService.getTrade(new GetOrderTradeBO(orderId, TradeTypes.PRODUCT_BUYING.getCode()));
        logs.info("【审核退款】交易信息:{}", trade);
        Assert.isTrue(BeanUtils.isNotNull(trade), "未找到交易信息");

        OrderDO update = new OrderDO();
        update.setOrderId(order.getOrderId());
        update.setRefundId(refund.getRefundId());
        update.setRefundCode(refundCode);
        Assert.isTrue(orderService.updateOrder(update), "申请失败");
        // 自动通过审核
        handleRefund(refund, trade, actualAmount);

    }

    /**
     * @param refund       退款信息
     * @param trade        交易信息
     * @param refundAmount 退款金额
     * @Title handleRefund
     * @Desc 处理退款信息
     * @Date 2024-09-18 13:58:18.066
     */
    public void handleRefund(RefundDO refund, TradeDO trade, BigDecimal refundAmount) {
        BigDecimal actualAmount = trade.getAmount();
        logs.info("【处理退款】购买交易金额{}元", actualAmount);
        long wechatActual = DecimalUtils.multiply(actualAmount, new BigDecimal(100));
        logs.info("【处理退款】微信购买金额{}分", wechatActual);

        refundAmount = BeanUtils.isNull(refundAmount) ? actualAmount : refundAmount;
        refund.setAmount(refundAmount);
        logs.info("【处理退款】退款交易金额{}元", refundAmount);

        Long wechatRefund = DecimalUtils.multiply(refundAmount, new BigDecimal(100));
        logs.info("【处理退款】微信退款金额{}分", wechatRefund);

        PayableBO payable = new PayableBO(trade.getTradeCode(), refund.getRefundCode(), noticeURLRefund, wechatActual, wechatRefund);
        WechatRefund result = wechatPayable.tradeRefund(payable);
        logs.info("【处理退款】微信响应信息:{}", result);

        Assert.isTrue(BeanUtils.isNotNull(result), "微信退款失败,请联系管理员核对信息");
        refund.setPayCode(result.getRefundId());

        Assert.isTrue(refundService.updateRefund(refund.getRefundId(), TradeStatus.DEPOSIT.getCode(), TradeStatus.APPLYING.getCode()), "审核失败");
        Assert.isTrue(orderService.updateOrderStatus(new OrderModifyStatusBO(trade.getOrderId(), OrderStatus.ORDER_REFUND.getCode(),
                Lists.newArrayList(OrderStatus.APPLY_REFUND.getCode()))), "审核失败");
    }


    /**
     * @param refund 退款申请信息
     * @Title callback
     * @Desc 退款回调处理
     * @Date 2024-04-23 13:01:25.677
     */
    @Transactional
    public void callback(RefundDO refund) {
        String orderCode = refund.getOrderCode();
        OrderDO order = orderService.getOrderByCode(orderCode);
        logs.info("【商品退款】订单流水号:{}信息[{}]", orderCode, order);
        Assert.isTrue(BeanUtils.isNotNull(order), "未找到订单信息");

        BigDecimal refundAmount = refund.getAmount();
        logs.info("【商品退款】退款申请金额:{}", refundAmount);

        Integer orderStatus = order.getOrderStatus();
        String orderContent = OrderStatus.get(orderStatus);
        Integer applyStatus = refund.getApplyStatus();
        String applyContent = TradeStatus.get(applyStatus);
        logs.info("【商品退款】订单状态={}:{},申请状态={}:{}", orderStatus, orderContent, applyStatus, applyContent);

        Assert.isTrue(Objects.equals(OrderStatus.ORDER_REFUND.getCode(), orderStatus), "订单已处理");
        Assert.isTrue(Objects.equals(TradeStatus.DEPOSIT.getCode(), applyStatus), "申请已处理");


        List<TradeDO> list = tradeService.listByOrderIds(Lists.newArrayList(refund.getOrderId()), PayTypes.REVENUE.getCode());
        Assert.isTrue(BeanUtils.isNotNull(list), "未找到分润信息");

        Map<Integer, BigDecimal> map = new HashMap<>();

//        Staff staff = staffService.select(order.getStaffId());
//        logs.info("【商品退款】员工信息：{}", staff);
//        Assert.isTrue(BeanUtils.isNotNull(staff), "未找到员工信息");
//        map.put(TradeTypes.PROFIT_SHARING.getCode(), staff.getRemainAmount());

        Long siteId = order.getManagerId();
        logs.info("【商品退款】网点ID：{}", siteId);
        SiteDO site = siteService.getById(siteId);
        logs.info("【商品退款】网点信息：{}", site);
        Assert.isTrue(BeanUtils.isNotNull(site), "未找到网点信息");

        Long siteBelongId = site.getBelongId();
        logs.info("【商品退款】网点所属ID：{}", siteBelongId);
        BelongDO siteBelong = BaseCache.getBelong(siteBelongId);
        Assert.isTrue(BeanUtils.isNotNull(siteBelong), "未找到网点信息");
        map.put(TradeTypes.MANAGER_SHARING.getCode(), siteBelong.getRemainAmount());

        Long agentId = order.getAgentId();
        logs.info("【商品退款】代理ID：{}", agentId);
        AgentDTO agent = BaseCache.getAgent(agentId);
        logs.info("【商品退款】代理信息：{}", agent);
        Assert.isTrue(BeanUtils.isNotNull(agent), "未找到代理信息");

        Long agentBelongId = agent.getBelongId();
        logs.info("【商品退款】代理所属ID：{}", agentBelongId);
        BelongDO agentBelong = BaseCache.getBelong(agentBelongId);
        Assert.isTrue(BeanUtils.isNotNull(agentBelong), "未找到代理信息");
        map.put(TradeTypes.PRODUCT_PROFIT.getCode(), agentBelong.getRemainAmount());

        Map<Integer, Boolean> flagMap = new HashMap<>();
        Map<Integer, BigDecimal> amountMap = new HashMap<>();

        for (TradeDO t : list) {
            TradeDO copy = new TradeDO();

            BeanUtils.clone(t, copy);
            Integer tradeType = copy.getTradeType();
            String typeContent = TradeTypes.get(tradeType);
            BigDecimal amount = BeanUtils.getDecimal(t.getAmount());
            logs.info("【商品退款】交易类型={}:{} 交易金额:{}", tradeType, typeContent, amount);

            amountMap.put(tradeType, amount);

            BigDecimal accountAmount = BeanUtils.getDecimal(map.get(tradeType));
            logs.info("【商品退款】账户余额:{}", accountAmount);
            copy.setPayType(PayTypes.CONSUME.getCode());
            copy.setPayCode(refund.getPayCode());
            copy.setPayTime(refund.getPayTime());
            copy.setTradeStatus(TradeStatus.SUCCESS.getCode());
            copy.setTradeType(TRADE_TYPES.get(tradeType));
            copy.setTradeMode(TradeMode.REFUND.getCode());
            // 假设是成功状态  从余额扣减交易金额
            copy.setAccountAmount(accountAmount.subtract(amount));

            // 分润冻结状态修改为成功
            if (Objects.equals(TradeStatus.DEPOSIT.getCode(), t.getTradeStatus())) {
                // 交易不是成功状态 未加入到余额中不做扣减
                copy.setAccountAmount(accountAmount);

                // 扣减冻结账户金额标识
                flagMap.put(tradeType, Boolean.TRUE);
                t.setTradeStatus(TradeStatus.SUCCESS.getCode());
                Long tradeId = t.getTradeId();
                logs.info("【商品退款】变更交易{}冻结为支付成功", tradeId);

                Assert.isTrue(tradeService.updateTradeAmount(new TradeModifyAmountBO(tradeId, accountAmount, TradeStatus.SUCCESS.getCode(),
                        Lists.newArrayList(TradeStatus.DEPOSIT.getCode()))), "冻结金额处理失败");
            }
            String tradeCode = UUIDUtils.tradeCode();
            copy.setTradeCode(tradeCode);
            // 创建退款交易信息
            copy.setTradeId(null);
            tradeService.createTrade(copy);
        }

//        Assert.isTrue(amountMap.containsKey(TradeTypes.PROFIT_SHARING.getCode()), "处理员工退款失败");
//
//        BigDecimal staffAmount = amountMap.get(TradeTypes.PROFIT_SHARING.getCode());
//        Staff staffAccount = new Staff();
//        staffAccount.setId(staff.getId());
//        if (flagMap.containsKey(TradeTypes.PROFIT_SHARING.getCode()))
//        {
//            logs.info("【商品退款】扣减员工账户冻结金额:{}", staffAmount);
//            staffAccount.setRefundAmount(staffAmount);
//            staffAccount.setFrozenAmount(staffAmount.negate());
//        }
//        else
//        {
//            logs.info("【商品退款】扣减员工账户剩余金额:{}", staffAmount);
//            staffAccount.setRefundAmount(staffAmount);
//            staffAccount.setRemainAmount(staffAmount.negate());
//        }
//        Assert.isTrue(staffService.updateStaffAccount(staffAccount), "员工退款失败");

        Assert.isTrue(amountMap.containsKey(TradeTypes.MANAGER_SHARING.getCode()), "处理经理用户退款失败");

        BelongAmountModifyBO amountModify = BelongAmountModifyBO.builder().build();
        amountModify.setBelongId(siteBelongId);
        BigDecimal managerAmount = amountMap.get(TradeTypes.MANAGER_SHARING.getCode());
        if (flagMap.containsKey(TradeTypes.MANAGER_SHARING.getCode())) {
            logs.info("【商品退款】扣减经理用户账户冻结金额:{}", managerAmount);
            amountModify.setRefundAmount(managerAmount);
            amountModify.setFrozenAmount(managerAmount.negate());
        } else {
            logs.info("【商品退款】扣减经理用户账户剩余金额:{}", managerAmount);
            amountModify.setRefundAmount(managerAmount);
            amountModify.setRemainAmount(managerAmount.negate());
        }
        Assert.isTrue(belongService.updateAccount(amountModify), "经理用户退款失败");


        Assert.isTrue(amountMap.containsKey(TradeTypes.PRODUCT_PROFIT.getCode()), "处理代理退款失败");

        BelongAmountModifyBO.BelongAmountModifyBOBuilder builder = BelongAmountModifyBO.builder();
        builder.belongId(agentBelongId);
        BigDecimal userAmount = amountMap.get(TradeTypes.PRODUCT_PROFIT.getCode());
        if (flagMap.containsKey(TradeTypes.PRODUCT_PROFIT.getCode())) {
            logs.info("【商品退款】扣减代理账户冻结金额:{}", userAmount);
            builder.refundAmount(userAmount);
            builder.frozenAmount(userAmount.negate());
        } else {
            logs.info("【商品退款】扣减代理账户剩余金额:{}", userAmount);
            builder.refundAmount(userAmount);
            builder.remainAmount(userAmount.negate());
        }
        Assert.isTrue(belongService.updateAccount(builder.build()), "代理退款失败");

        Long refundId = refund.getRefundId();
        logs.info("【商品退款】申请{}修改状态为支付成功", refundId);
        Assert.isTrue(refundService.updateRefund(refundId, TradeStatus.SUCCESS.getCode(), TradeStatus.DEPOSIT.getCode()), "退款交易处理失败");

        Long orderId = refund.getOrderId();
        logs.info("【商品退款】订单{}修改状态为已退款", orderId);

        Assert.isTrue(orderService.updateOrderStatus(new OrderModifyStatusBO(orderId, OrderStatus.REFUND_FINISH.getCode(),
                Lists.newArrayList(OrderStatus.ORDER_REFUND.getCode()))), "退款订单处理失败");
        orderConsumer.backCoupon(orderId);
    }

    /**
     * @return List<Refund>
     * @Title searchAuditRefund
     * @Intro 获取失败审核退款列表
     * @Date 2024-05-13 00:03:14.836
     */
    public List<RefundDO> searchAuditRefund(GetAuditApplyBO bo) {
        return refundService.searchAuditRefund(bo);
    }

    /*---------------------------------------搜索栏--------------------------------------*/

    /**
     * @param memberName 顾客名称
     * @Title searchMemberName
     * @Desc 根据顾客名称匹配搜索
     * @Date 2024-09-09 11:42:22.460
     * @Return List<String> 匹配结果
     */
    public List<String> searchMemberName(String memberName) {
        RefundParam param = new RefundParam();
        param.setMemberName(memberName);
        param.setSearchFiled("o.member_name");
        List<String> list = refundService.searchTableField(param);
        return BeanUtils.isNotNull(list) ? list : new ArrayList<>();
    }

    /**
     * @param memberPhone 顾客手机号
     * @Title searchMemberPhone
     * @Desc 根据顾客手机号匹配搜索
     * @Date 2024-09-09 11:42:45.966
     * @Return List<String> 匹配结果
     */
    public List<String> searchMemberPhone(String memberPhone) {
        RefundParam param = new RefundParam();
        param.setMemberPhone(memberPhone);
        param.setSearchFiled("o.member_phone");
        List<String> list = refundService.searchTableField(param);
        return BeanUtils.isNotNull(list) ? list : new ArrayList<>();
    }

    /**
     * @param productName 商品名称
     * @Title searchProductName
     * @Desc 根据商品名称匹配搜索
     * @Date 2024-09-09 11:43:06.925
     * @Return List<String> 匹配结果
     */
    public List<String> searchProductName(String productName) {
        RefundParam param = new RefundParam();
        param.setProductName(productName);
        param.setSearchFiled("o.product_name");
        List<String> list = refundService.searchTableField(param);
        return BeanUtils.isNotNull(list) ? list : new ArrayList<>();
    }

    /**
     * @param containerName 货柜名称
     * @Title searchContainerName
     * @Desc 根据货柜名称匹配搜索
     * @Date 2024-09-09 11:43:22.168
     * @Return List<String> 匹配结果
     */
    public List<String> searchContainerName(String containerName) {
        RefundParam param = new RefundParam();
        param.setContainerName(containerName);
        param.setSearchFiled("o.container_name");
        List<String> list = refundService.searchTableField(param);
        return BeanUtils.isNotNull(list) ? list : new ArrayList<>();
    }

}
