package com.yunji.order.business;

import com.google.common.collect.Lists;
import com.yunji.base.bo.BelongAmountModifyBO;
import com.yunji.base.domain.BelongDO;
import com.yunji.base.dto.AgentDTO;
import com.yunji.base.enums.SystemName;
import com.yunji.base.service.AgentService;
import com.yunji.base.service.BelongService;
import com.yunji.base.service.SiteService;
import com.yunji.cabinet.bo.CabinetBO;
import com.yunji.cabinet.bo.CabinetCellBO;
import com.yunji.cabinet.bo.CabinetCellSelectQueryBO;
import com.yunji.cabinet.bo.CabinetSelectQueryBo;
import com.yunji.cabinet.business.HardwareInteract;
import com.yunji.cabinet.domain.CabinetCell;
import com.yunji.cabinet.domain.CabinetDO;
import com.yunji.cabinet.enums.CellStatus;
import com.yunji.cabinet.service.ICabinetCellService;
import com.yunji.cabinet.service.ICabinetService;
import com.yunji.common.base.BaseBusiness;
import com.yunji.common.constant.LogicCode;
import com.yunji.common.enums.business.StorageStatus;
import com.yunji.common.enums.business.StorageType;
import com.yunji.common.enums.business.TradeMode;
import com.yunji.common.enums.common.RoleTypes;
import com.yunji.common.exception.ServiceException;
import com.yunji.common.model.domain.SiteDO;
import com.yunji.common.model.dto.LoginInfo;
import com.yunji.common.utils.ConvertDataUtil;
import com.yunji.common.utils.DecimalUtils;
import com.yunji.common.utils.TimeUtils;
import com.yunji.common.utils.bean.BeanUtils;
import com.yunji.common.utils.uuid.UUIDUtils;
import com.yunji.coupon.bo.CouponAmtBO;
import com.yunji.coupon.bo.UseCouponBO;
import com.yunji.coupon.doamin.CouponOrderDO;
import com.yunji.order.bo.*;
import com.yunji.order.business.delay.RedissonQueue;
import com.yunji.order.business.remote.WechatDelivered;
import com.yunji.order.consumer.OrderConsumer;
import com.yunji.order.convert.OrderConvert;
import com.yunji.order.domain.OrderDO;
import com.yunji.order.domain.RefundDO;
import com.yunji.order.domain.TradeDO;
import com.yunji.order.dto.OrderPageDTO;
import com.yunji.order.dto.OrderParam;
import com.yunji.order.emuns.*;
import com.yunji.order.service.OrderService;
import com.yunji.order.service.RefundService;
import com.yunji.order.service.TradeService;
import com.yunji.order.vo.OrderVO;
import com.yunji.product.bo.ProductBelongBO;
import com.yunji.product.cache.ProductCache;
import com.yunji.product.domain.ProductDO;
import com.yunji.product.service.IProductService;
import com.yunji.storage.domain.StorageRecordsDO;
import com.yunji.storage.domain.StorageTicketDO;
import com.yunji.storage.enums.DeletableStatus;
import com.yunji.storage.enums.StorageBusinessType;
import com.yunji.storage.service.IStorageRecordsService;
import com.yunji.storage.service.IStorageTicketService;
import com.yunji.system.context.SystemContext;
import com.yunji.system.service.TokenService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.Assert;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collectors;

/**
 * @Project: yunji-cabinet-mall
 * @Package: com.yunji.order.business
 * @Title: OrderBusiness
 * @Description: 订单业务处理
 * <p>
 * History:
 * Date                     Version     Author          Summary
 * ============================================================
 * 2024-04-10 14:11:15      V1.0        XiaoZhang       新建类
 */
@Component
public class OrderBusiness extends BaseBusiness {

    @Resource
    private WechatDelivered delivered;

    @Resource
    private HardwareInteract interact;

    @Resource
    private SiteService siteService;

    @Resource
    private AgentService agentService;

    @Resource
    private BelongService belongService;

    @Resource
    private TokenService tokenService;

    @Resource
    private OrderService orderService;

    @Resource
    private IProductService productService;

    @Resource
    private TradeService tradeService;

    @Resource
    private IStorageTicketService storageTicketService;

    @Resource
    private IStorageRecordsService storageRecordsService;

    @Resource
    private RefundService refundService;

    @Resource
    private ICabinetService cabinetService;

    @Resource
    private ICabinetCellService cellService;

    @Resource
    private RedissonQueue redissonQueue;

    @Resource
    private OrderConsumer orderConsumer;

    private static final String TRADE_ALREADY_CLOSE = "交易已关闭,无需重复关闭";

    private static final String TRADE_UNDER_WAY = "交易进行中,无法关闭";


    @Value("${codePrefix.order:D}")
    private String codePrefix;

    /***
     * @param param 过滤信息
     * @return List<Order> 订单集合
     * @Title searchOrders
     * @Desc 后台查询订单列表
     * @Date 2024-04-22 15:33:23.427
     */
//    public List<Order> searchOrders(OrderPageDTO param) {
//        List<Order> list = orderService.searchOrders(param);
//        return OrderConvert.concealMemberPhone(userType, list);
//    }

    /**
     * @return List<Order> 订单集合
     * @Title searchOrder
     * @Desc 搜索订单信息列表
     * @Date 2024-04-10 14:41:13
     */
    public List<OrderDO> orderScopeList(OrderPageDTO pageDTO) {
        List<OrderDO> list = orderService.orderScopeList(pageDTO);
        List<Long> orderIds = ConvertDataUtil.list2FieldList(list, OrderDO::getOrderId);
        List<TradeDO> tradeList = tradeService.listByOrderIds(orderIds, PayTypes.REVENUE.getCode());
        Map<Long, Map<Integer, TradeDO>> collect = tradeList.stream().collect(Collectors.groupingBy(TradeDO::getOrderId,
                Collectors.toMap(TradeDO::getTradeType, a -> a, (k1, k2) -> k1)));
        boolean plate = SystemContext.isPlate();
        for (OrderDO o : list) {
            if (!collect.containsKey(o.getOrderId())) {
                continue;
            }
            Map<Integer, TradeDO> tradeMap = collect.get(o.getOrderId());
            if (tradeMap.containsKey(TradeTypes.AGENT_COSTING.getCode())) {
                TradeDO trade = tradeMap.get(TradeTypes.AGENT_COSTING.getCode());
                o.setAgentScale(trade.getAmount());
            }
            if (tradeMap.containsKey(TradeTypes.MANAGER_SHARING.getCode())) {
                TradeDO trade = tradeMap.get(TradeTypes.MANAGER_SHARING.getCode());
                o.setSiteScale(trade.getAmount());
                o.setManagerPhone(trade.getPhone());
            }
            o.setMinusAmount(BigDecimal.ZERO);
            o.setTotalAmount(o.getActualAmount());
            if (!plate) {
                o.setMemberPhone(OrderConvert.encryptMemberPhone(o.getMemberPhone()));
                o.setCostPrice(null);
            }
        }
        return list;
    }

    /**
     * @param order
     * @Title searchMemberOrder
     * @Desc 顾客查看订单列表
     * @Date 2024-09-14 18:15:34.426
     * @Return List<Order>
     */
    public List<OrderDO> searchMemberOrder(ListOrderMemberBO order) {
        order.setMemberId(SystemContext.getUserId());
        order.setReadStatus(ReadStatus.READ.getCode());
        return orderService.orderListByMember(order);
    }

    /**
     * @param status 状态数组
     * @Title searchOrderStatus
     * @Desc 获取T-1订单数据
     * @Date 2024-05-11 15:09:52.562
     * @Return List<Order> 订单列表
     */
    public List<OrderDO> searchOrderStatus(Integer... status) {
        return orderService.searchOrderStatus(status);
    }

    /**
     * @Title sendProductStatus
     * @Desc 获取T-1待发货订单数据
     * @Date 2024-05-11 15:09:52.562
     * @Return List<Order> 待发货订单列表
     */
    public List<OrderDO> sendProductOrder(ListDeliveryOrderBO bo) {
        return orderService.listDeliveryOrder(bo);
    }

    /**
     * @Title searchScaleOrder
     * @Desc 获取T-2天完成订单数据
     * @Date 2024-05-11 15:09:52.562
     * @Return List<Order> 待发货订单列表
     */
    public List<OrderDO> searchScaleOrder(ListScaleOrderBO bo) {
        return orderService.ListScaleOrder(bo);
    }


    public OrderDO selectOrder(Long id) {
        OrderDO order = orderService.getOrderById(id);
        if (BeanUtils.isNull(order)) {
            return null;
        }
        List<RefundDO> list = refundService.listByOrderId(id);
        order.setRefunds(list);
        if (!SystemContext.isPlate())
            order.setMemberName(OrderConvert.encryptMemberPhone(order.getMemberPhone()));
        return order;
    }

    public OrderDO getOrderById(Long id) {
        return orderService.getOrderById(id);
    }

    /**
     * @Title updateOrder
     * @Desc 更新订单信息
     * @Date 2024-04-10 14:42:16
     * @Param order 订单信息
     */
    public void updateOrder(OrderDO order) {
        Assert.isTrue(orderService.updateOrder(order), "更新失败");
    }

    /**
     * @Title deleteOrder
     * @Desc 批量删除订单信息
     * @Date 2024-04-10 14:43:18
     * @Param order 过滤信息
     * @Param ids 删除订单主键
     */
    public void deleteOrder(Long... ids) {
        Assert.isTrue(orderService.deleteOrders(ids), "删除失败");
    }

    /**
     * @Title createOrder
     * @Desc 创建订单信息
     * @Date 2024-04-10 14:42:22
     * @Param order 订单信息
     */
    @Transactional
    public Long createOrder(OrderVO vo) {
        logs.info("【商品订单】购买信息：{}", vo);
        LoginInfo user = SystemContext.getUser();
        logs.info("【商品订单】顾客信息：{}", user);
        Assert.isTrue(BeanUtils.isNotNull(user), "请先登录再进行选购商品");

        String qrcode = vo.getQrcode();
        Integer ordinal = vo.getOrdinal();
        logs.info("【商品订单】购买信息：智能柜:{}, 格子序号:{}", qrcode, ordinal);
        Assert.isTrue(BeanUtils.isNotNull(qrcode), "未找到货柜信息");
        Assert.isTrue(BeanUtils.isNotNull(ordinal), "未找到商品信息");

        //同一个商品再未支付前不能再创建订单
        OrderDO orderParam = new OrderDO();
        orderParam.setQrCode(qrcode);
        orderParam.setOrdinal(ordinal);
        orderParam.setMemberId(user.getUserId());
        orderParam.setOrderStatus(OrderStatus.WAIT_PAYING.getCode());
        Long existOrderId = orderService.getOrderIdByQrcode(new GetOrderQrcodeBO(user.getUserId(), OrderStatus.WAIT_PAYING.getCode(), ordinal, qrcode));
        if (existOrderId != null) {
            throw new ServiceException(501, existOrderId.toString());
        }
        Long failPayOrderId = orderService.getOrderIdByQrcode(new GetOrderQrcodeBO(user.getUserId(), OrderStatus.PAY_FAILURE.getCode(), ordinal, qrcode));
        if (failPayOrderId != null) {
            throw new ServiceException(501, failPayOrderId.toString());
        }

        CabinetBO bo = cabinetService.select(CabinetSelectQueryBo.builder().qrcode(qrcode).build());
        Assert.isTrue(BeanUtils.isNotNull(bo), "未找到货柜信息");
        CabinetDO cabinet = bo.getCabinet();

        Long cabinetId = cabinet.getContainerId();
        Long belongId = cabinet.getBelongId();
        logs.info("【商品订单】货柜ID:{},货柜所属ID:{}", cabinetId, belongId);

        CabinetCellBO cellBO = orderConsumer.getCabinetCell(CabinetCellSelectQueryBO.builder().cabinetId(cabinetId).ordinal(ordinal).build());
        Assert.isTrue(BeanUtils.isNotNull(bo), "未找到货柜格子信息");
        CabinetCell cell = cellBO.getCell();
        ProductBelongBO productBelongBO = cellBO.getProductBelongBO();

        String imei = cabinet.getChipImei();
        Assert.isTrue(BeanUtils.isNotNull(imei), "未找到机柜信息");

        Long siteId = cabinet.getManagerId();
        logs.info("【商品订单】站点ID：{}", siteId);
        SiteDO site = siteService.getById(siteId);
        logs.info("【商品订单】站点信息：{}", site);
        Assert.isTrue(BeanUtils.isNotNull(site), "未找到站点信息");

        Long agentId = cabinet.getAgentId();
        logs.info("【商品订单】代理商ID：{}", agentId);
        AgentDTO agent = agentService.select(agentId);
        Assert.isTrue(BeanUtils.isNotNull(agent), "未找到代理商信息");

        // 判断状态
        Integer cellStatus = cell.getStatus();
        logs.info("【商品订单】商品出售状态：{}", cellStatus);
        Assert.isTrue(CellStatus.ENABLE.getCode().equals(cellStatus), "商品已售罄");

        BigDecimal salePrice = productBelongBO.getPrice();
        BigDecimal onSalePrice = productBelongBO.getDiscountPrice();
        logs.info("【商品订单】商品价格:{},销售价格:{}", salePrice, onSalePrice);

        Assert.isTrue(DecimalUtils.more(onSalePrice), "商品标价有误,请选择其他商品");

        OrderDO order = new OrderDO();

        // 复制网点信息
        BeanUtils.clone(site, order);
        // 复制商品信息
        BeanUtils.clone(cell, order);
        // 复制货柜信息
        BeanUtils.clone(cabinet, order);
        // 防止复制创建时间
        order.setCreateTime(null);
        // 补充代理信息
        order.setManagerId(siteId);
        order.setManagerName(site.getSiteName());
        order.setSiteId(siteId);
        order.setAgentId(agent.getId());
        order.setAgentName(agent.getAgentName());
        order.setAgentPhone(agent.getAgentTel());

        // 补充网点信息
        order.setContactName(site.getSiteContacts());
        order.setContactPhone(site.getSiteTel());

        ProductDO pd = ProductCache.getProduct(productBelongBO.getId());
        // 补充商品信息
        order.setProductId(pd.getId());
        order.setProductName(pd.getProductName());
        order.setSku(pd.getSku());
        order.setProductType(pd.getProductType());
        order.setProductNums(pd.getUnitAmount());
        order.setProductUnits(pd.getUnitId());
        order.setSubTitle(pd.getSubTitle());
        order.setAlbumPics(pd.getAlbumPics());
        order.setSalePrice(salePrice);
        order.setCostPrice(pd.getCostPrice());
        order.setOnSalePrice(onSalePrice);
        order.setQrCode(qrcode);
        // 处理顾客信息
        order.setMemberId(user.getUserId());
        order.setMemberName(user.getNickname());
        order.setMemberPhone(user.getPhone());
        order.setOpenId(user.getOpenId());

        order.setPayMode(PayMode.WECHAT.getCode());
        logs.info("【商品订单】订单信息：{}", order);

        logs.info("【商品订单】{}货柜下发检查信息", imei);
        interact.checked(imei);

        String orderCode = UUIDUtils.orderCode(codePrefix);
        logs.info("【商品订单】订单流水号{}", orderCode);

        // 优惠券
        if (vo.getCouponId() != null) {
            CouponAmtBO couponAmt = orderConsumer.getCouponAmtById(vo.getCouponId(), onSalePrice);
            if (couponAmt == null) {
                logs.error("OrderBusiness create order getCouponAmtById fail ,CouponId:{} ", vo.getCouponId());
                throw new RuntimeException("使用的优惠券的金额不存在");
            } else {
                BigDecimal couponAmount = couponAmt.getCouponAmount();
                order.setCouponAmount(couponAmount);
                order.setTotalAmount(salePrice);
                BigDecimal actualAmount = onSalePrice.subtract(couponAmount);
                order.setActualAmount(DecimalUtils.lessOrEquals(actualAmount) ? new BigDecimal("0.01") : actualAmount);
                order.setMinusAmount(salePrice.subtract(onSalePrice));
            }
        } else {
            order.setCouponAmount(BigDecimal.ZERO);
            order.setTotalAmount(salePrice);
            order.setActualAmount(onSalePrice);
            order.setMinusAmount(salePrice.subtract(onSalePrice));
        }
        order.setOrderCode(orderCode);
        order.setOrderStatus(OrderStatus.WAIT_PAYING.getCode());
        orderService.createOrder(order);
        if (vo.getCouponId() != null) {
            CouponOrderDO coDomain = new CouponOrderDO();
            coDomain.setOrderId(order.getOrderId());
            coDomain.setOrderCode(orderCode);
            coDomain.setCouponId(vo.getCouponId());
            boolean rs = orderConsumer.userCoupon(new UseCouponBO(coDomain, null, order.getCouponAmount()));
            if (!rs)
                logs.error("OrderBusiness create order use coupon fail ,CouponId:{}", vo.getCouponId());
            Assert.isTrue(rs, "优惠券已被使用");
        }
        TradeDO trade = new TradeDO();
        BeanUtils.clone(order, trade);
        String tradeCode = UUIDUtils.tradeCode();
        logs.info("【商品订单】交易流水号{}", tradeCode);
        trade.setTradeCode(tradeCode);
        trade.setTradeType(TradeTypes.PRODUCT_BUYING.getCode());
        trade.setTradeMode(TradeMode.ORDER.getCode());
        trade.setUserId(user.getUserId());
        trade.setNickName(user.getNickname());
        trade.setPhone(user.getPhone());
        trade.setOpenId(user.getOpenId());
        trade.setContent(productBelongBO.getProductName());
        trade.setUserType(RoleTypes.USER.getCode());
        trade.setAmount(order.getActualAmount());
        tradeService.createTrade(trade);

        // 放入定时器
        redissonQueue.setClosedQueue(order);

        StorageTicketDO storageTicket = new StorageTicketDO();
        List<StorageRecordsDO> recordsList = new ArrayList<>();

        Long orderId = order.getOrderId();
        logs.info("【商品订单】订单ID:{}", orderId);

        Integer businessType = StorageBusinessType.SALES_BUSINESS.getCode();
        logs.info("【商品订单】业务类型:{}", businessType);

        storageTicket.setBusinessId(orderId);
        storageTicket.setBusinessCode(orderCode);
        storageTicket.setBusinessType(businessType);
        storageTicket.setStorageType(StorageType.OUT_STORAGE.getCode());
        storageTicket.setDeletable(DeletableStatus.CAN_NOT.getCode());

        String ticketCode = UUIDUtils.outStorageCode();
        logs.info("【商品订单】出库单据Code:{}", ticketCode);

        BelongDO belong = belongService.getBySiteId(RoleTypes.SITE.getCode(), siteId);
        Assert.isTrue(BeanUtils.isNotNull(belong), "未找到所属信息");

        Long outBelongId = belong.getBelongId();
        logs.info("【商品订单】出库单位:{}", outBelongId);

        storageTicket.setOperateTime(TimeUtils.getNowDate());
        storageTicket.setOperateName(SystemName.ENABLED.getText());
        storageTicket.setTicketCode(ticketCode);
        storageTicket.setStorageStatus(StorageStatus.WAIT_STORAGE.getCode());
        storageTicket.setBelongId(outBelongId);
        storageTicket.setUseStatus(LogicCode.YES);

        logs.info("【商品订单】出入库单据信息:{}", storageTicket);
        Assert.isTrue(storageTicketService.create(storageTicket), "新增失败");

        StorageRecordsDO storageRecords = new StorageRecordsDO();
        BeanUtils.clone(storageTicket, storageRecords);
        Long productId = order.getProductId();
        ProductDO product = productService.select(productId);
        logs.info("【商品订单】商品信息:{}", product);
        Assert.isTrue(BeanUtils.isNotNull(product), "未找到商品信息");

        storageRecords.setProductId(productId);
        storageRecords.setProductName(product.getProductName());
        storageRecords.setProductSku(product.getSku());
        storageRecords.setUnitId(product.getUnitId());
        storageRecords.setExpectQuantity(new BigDecimal("1"));

        storageRecords.setActualQuantity(new BigDecimal("1"));
        storageRecords.setOperateTime(TimeUtils.getNowDate());

        recordsList.add(storageRecords);

        logs.info("【商品订单】出入库记录:{}", recordsList);
        Assert.isTrue(storageRecordsService.create(storageRecords), "新增失败");

        // 放入计时器
        return orderId;
    }

    /**
     * @Title finishOrder
     * @Desc 完成订单信息
     * @Date 2024-04-16 20:31:44
     * @Param orderId 订单ID
     */
    @Transactional
    public void finishOrder(Long orderId) {
        logs.info("【完成支付】订单ID:{}", orderId);
        OrderDO order = orderService.getOrderById(orderId);
        logs.info("【完成支付】订单信息:{}", order);
        Assert.isTrue(BeanUtils.isNotNull(order), "未找到订单信息,支付失败");

        TradeDO trade = tradeService.getTrade(new GetOrderTradeBO(orderId, TradeTypes.PRODUCT_BUYING.getCode()));
        logs.info("【完成支付】交易信息:{}", trade);
        Assert.isTrue(BeanUtils.isNotNull(trade), "未找到交易信息,支付失败");

        Integer tradeStatus = trade.getTradeStatus();
        String tradeContent = TradeStatus.get(tradeStatus);
        logs.info("【完成支付】交易状态={},{}", tradeStatus, tradeContent);
        if (Objects.equals(TradeStatus.APPLYING.getCode(), tradeStatus)) {
            return;
        }

        Integer orderStatus = order.getOrderStatus();
        String orderContent = OrderStatus.get(orderStatus);
        logs.info("【完成支付】订单状态={},{}", orderStatus, orderContent);
        if (Objects.equals(OrderStatus.WAIT_PAYING.getCode(), orderStatus)) {
            return;
        }

        try {
            Long tradeId = trade.getTradeId();
            logs.info("【完成支付】更新{}交易为入账状态", tradeId);
            tradeService.updateTradeStatus(new TradeModifyStatusBO(tradeId, TradeStatus.DEPOSIT.getCode(), Lists.newArrayList(TradeStatus.APPLYING.getCode())));
            logs.info("【完成支付】更新{}订单为支付状态", orderId);
            orderService.updateOrderStatus(new OrderModifyStatusBO(orderId, OrderStatus.PAY_SUCCESS.getCode(), Lists.newArrayList(OrderStatus.WAIT_PAYING.getCode())));
        } catch (Exception e) {
            logs.info("支付完成");
        }
    }

    /**
     * @Title cancelOrder
     * @Desc 取消订单信息
     * @Date 2024-04-13 17:39:13
     * @Param orderId 订单ID
     */
    @Transactional
    public void cancelOrder(Long orderId) {
        logs.info("【取消订单】订单ID:{}", orderId);
        OrderDO order = orderService.getOrderById(orderId);
        logs.info("【取消订单】订单信息:{}", order);
        Assert.isTrue(BeanUtils.isNotNull(order), "未找到订单信息,取消失败");

        TradeDO trade = tradeService.getTrade(new GetOrderTradeBO(orderId, TradeTypes.PRODUCT_BUYING.getCode()));
        logs.info("【取消订单】交易信息:{}", trade);
        Assert.isTrue(BeanUtils.isNotNull(trade), "未找到交易信息,取消失败");

        Integer tradeStatus = trade.getTradeStatus();
        String tradeContent = TradeStatus.get(tradeStatus);
        logs.info("【取消订单】交易状态={},{}", tradeStatus, tradeContent);
        String tradeMessage = Objects.equals(TradeStatus.CLOSED.getCode(), tradeStatus) ? TRADE_ALREADY_CLOSE : TRADE_UNDER_WAY;
        Assert.isTrue(Objects.equals(TradeStatus.APPLYING.getCode(), tradeStatus), tradeMessage);

        Integer orderStatus = order.getOrderStatus();
        String orderContent = OrderStatus.get(orderStatus);
        logs.info("【取消订单】订单状态={},{}", orderStatus, orderContent);
        String orderMessage = Objects.equals(OrderStatus.ORDER_CLOSED.getCode(), orderStatus) ? "订单已关闭,操作失败" : "订单进行中,无法取消";
        Assert.isTrue(Objects.equals(OrderStatus.WAIT_PAYING.getCode(), orderStatus), orderMessage);

        Long tradeId = trade.getTradeId();
        logs.info("【取消订单】更新{}交易状态为支付失败", tradeId);

        Assert.isTrue(tradeService.updateTradeStatus(new TradeModifyStatusBO(tradeId, TradeStatus.FAILURE.getCode(),
                Lists.newArrayList(TradeStatus.APPLYING.getCode()))), "取消支付失败,请联系管理员");

        logs.info("【取消订单】更新{}订单状态为支付失败", orderId);

        Assert.isTrue(orderService.updateOrderStatus(new OrderModifyStatusBO(orderId, OrderStatus.PAY_FAILURE.getCode(), Lists.newArrayList(OrderStatus.WAIT_PAYING.getCode()))), "取消支付失败,请联系管理员");
        //orderConsumer.backCoupon(orderId);
    }

    /**
     * @Title closedOrder
     * @Desc 人工手动关闭订单
     * @Date 2024-04-13 17:39:13
     * @Param orderId 订单ID
     */
    @Transactional
    public void closedOrder(Long orderId) {
        logs.info("【手动关闭订单】订单ID:{}", orderId);
        OrderDO order = orderService.getOrderById(orderId);
        logs.info("【手动关闭订单】订单信息:{}", order);
        Assert.isTrue(BeanUtils.isNotNull(order), "未找到订单信息,关闭失败");

        TradeDO trade = tradeService.getTrade(new GetOrderTradeBO(orderId, TradeTypes.PRODUCT_BUYING.getCode()));
        logs.info("【手动关闭订单】交易信息:{}", trade);
        Assert.isTrue(BeanUtils.isNotNull(trade), "未找到交易信息,关闭失败");

        Integer tradeStatus = trade.getTradeStatus();
        String tradeContent = TradeStatus.get(tradeStatus);
        logs.info("【手动关闭订单】交易状态={},{}", tradeStatus, tradeContent);
        String tradeMessage = Objects.equals(TradeStatus.CLOSED.getCode(), tradeStatus) ? TRADE_ALREADY_CLOSE : TRADE_UNDER_WAY;
        Assert.isTrue((Objects.equals(TradeStatus.APPLYING.getCode(), tradeStatus) || Objects.equals(TradeStatus.FAILURE.getCode(), tradeStatus)), tradeMessage);

        Integer orderStatus = order.getOrderStatus();
        String orderContent = OrderStatus.get(orderStatus);
        logs.info("【手动关闭订单】订单状态={},{}", orderStatus, orderContent);

        OrderDO update = new OrderDO();
        update.setOrderId(orderId);
        update.setClosedTime(new Date());
        update.setClosedType(CloseTypes.MANUAL.getCode());
        Assert.isTrue(orderService.updateOrder(update), "记录订单信息失败");

        String orderMessage = Objects.equals(OrderStatus.ORDER_CLOSED.getCode(), orderStatus) ? "订单已关闭,无需重复关闭" : "订单进行中,无法关闭";
        Assert.isTrue((Objects.equals(OrderStatus.WAIT_PAYING.getCode(), orderStatus) || Objects.equals(OrderStatus.PAY_FAILURE.getCode(), orderStatus)), orderMessage);

        Long tradeId = trade.getTradeId();
        logs.info("【手动关闭订单】更新{}交易状态为关闭", tradeId);
        Assert.isTrue(tradeService.updateTradeStatus(new TradeModifyStatusBO(tradeId, TradeStatus.CLOSED.getCode(),
                Lists.newArrayList(TradeStatus.APPLYING.getCode(), TradeStatus.FAILURE.getCode()))), "人工关闭订单失败,请联系管理员");
        logs.info("【手动关闭订单】更新{}订单状态为关闭", orderId);

        Assert.isTrue(orderService.updateOrderStatus(new OrderModifyStatusBO(orderId, OrderStatus.ORDER_CLOSED.getCode(),
                Lists.newArrayList(OrderStatus.WAIT_PAYING.getCode(), OrderStatus.PAY_FAILURE.getCode()))), "关闭订单失败,请联系管理员");
        orderConsumer.backCoupon(orderId);
    }

    /**
     * @param order 订单信息
     * @Title closedOrder
     * @Desc 系统自动关闭订单
     * @Date 2024-05-11 15:19:29.476
     */
    @Transactional
    public void closedOrder(OrderDO order) {
        logs.info("【自动关闭订单】订单信息:{}", order);
        Assert.isTrue(BeanUtils.isNotNull(order), "未找到订单信息,关闭失败");

        Long orderId = order.getOrderId();

        TradeDO trade = tradeService.getTrade(new GetOrderTradeBO(orderId, TradeTypes.PRODUCT_BUYING.getCode()));

        logs.info("【自动关闭订单】交易信息:{}", trade);
        Assert.isTrue(BeanUtils.isNotNull(trade), "未找到交易信息,关闭失败");

        Integer tradeStatus = trade.getTradeStatus();
        String tradeContent = TradeStatus.get(tradeStatus);
        logs.info("【自动关闭订单】交易状态={},{}", tradeStatus, tradeContent);

        String tradeMessage = Objects.equals(TradeStatus.CLOSED.getCode(), tradeStatus) ? TRADE_ALREADY_CLOSE : TRADE_UNDER_WAY;
        Assert.isTrue((Objects.equals(TradeStatus.APPLYING.getCode(), tradeStatus) || Objects.equals(TradeStatus.FAILURE.getCode(), tradeStatus)), tradeMessage);

        Integer orderStatus = order.getOrderStatus();
        String orderContent = OrderStatus.get(orderStatus);
        logs.info("【自动关闭订单】订单状态={},{}", orderStatus, orderContent);

        OrderDO update = new OrderDO();
        update.setOrderId(orderId);
        update.setClosedTime(new Date());
        update.setClosedType(CloseTypes.SYSTEM.getCode());
        Assert.isTrue(orderService.updateOrder(update), "记录订单信息失败");

        String orderMessage = Objects.equals(OrderStatus.ORDER_CLOSED.getCode(), orderStatus) ? "订单已关闭,无需重复关闭" : "订单进行中,无法关闭";
        Assert.isTrue((Objects.equals(OrderStatus.WAIT_PAYING.getCode(), orderStatus) || Objects.equals(OrderStatus.PAY_FAILURE.getCode(), orderStatus)), orderMessage);

        Long tradeId = trade.getTradeId();
        logs.info("【自动关闭订单】更新{}交易状态为关闭", tradeId);
        Assert.isTrue(tradeService.updateTradeStatus(new TradeModifyStatusBO(tradeId, TradeStatus.CLOSED.getCode(),
                Lists.newArrayList(TradeStatus.APPLYING.getCode(), TradeStatus.FAILURE.getCode()))), "人工关闭订单失败,请联系管理员");

        logs.info("【自动关闭订单】更新{}订单状态为关闭", orderId);
        Assert.isTrue(orderService.updateOrderStatus(new OrderModifyStatusBO(orderId, OrderStatus.ORDER_CLOSED.getCode(),
                Lists.newArrayList(OrderStatus.WAIT_PAYING.getCode(), OrderStatus.PAY_FAILURE.getCode()))), "关闭订单失败,请联系管理员");
        orderConsumer.backCoupon(orderId);
    }

    /**
     * @Title settlements
     * @Desc 交易清算
     * @Date 2024-05-11 16:25:12.390
     */
    @Transactional
    public void settlements(OrderScaleBO orderScale) {
        logs.info("【订单解冻】订单信息{}", orderScale);
        Assert.isTrue(BeanUtils.isNotNull(orderScale), "未找到订单解冻信息");
        Long orderId = orderScale.getOrderId();
        Integer orderStatus = orderScale.getOrderStatus();
        String orderContent = OrderStatus.get(orderStatus);
        logs.info("【订单分润】订单状态={}:{}", orderStatus, orderContent);
        Assert.isTrue(OrderStatus.ORDER_FINISH.getCode().equals(orderStatus), "订单未完成");
        List<TradeDO> list = tradeService.listByOrderIds(Lists.newArrayList(orderId), PayTypes.REVENUE.getCode());
        Map<Integer, BigDecimal> amountMap = new HashMap<>();
        Long managerId = orderScale.getManagerId();
        logs.info("【订单分润】订单网点ID:{}", managerId);
        SiteDO site = siteService.getById(managerId);
        Assert.isTrue(BeanUtils.isNotNull(site), "获取经理用户/网点信息失败");
        Long siteBelongId = site.getBelongId();
        logs.info("【订单分润】订单网点所属ID:{}", siteBelongId);
        BelongDO siteBelong = belongService.getById(siteBelongId);
        Assert.isTrue(BeanUtils.isNotNull(siteBelong), "获取经理用户/网点信息失败");
        amountMap.put(TradeTypes.MANAGER_SHARING.getCode(), siteBelong.getRemainAmount());
//        Long staffId = order.getStaffId();
//        Staff staff = staffService.select(staffId);
//        Assert.isTrue(BeanUtils.isNotNull(staff), "获取员工信息失败");
//        amountMap.put(TradeTypes.PROFIT_SHARING.getCode(), staff.getRemainAmount());

        Long agentId = orderScale.getAgentId();
        logs.info("【订单分润】订单代理ID:{}", managerId);
        AgentDTO agent = agentService.select(agentId);
        Assert.isTrue(BeanUtils.isNotNull(agent), "获取代理信息失败");
        Long agentBelongId = agent.getBelongId();
        logs.info("【订单分润】订单网点所属ID:{}", agentBelongId);
        BelongDO agentBelong = belongService.getById(agentBelongId);
        Assert.isTrue(BeanUtils.isNotNull(agentBelong), "获取代理信息失败");
        amountMap.put(TradeTypes.PRODUCT_PROFIT.getCode(), agentBelong.getRemainAmount());


        Map<Integer, BigDecimal> map = new HashMap<>();
        for (TradeDO trade : list) {
            Integer tradeType = trade.getTradeType();
            String tradeContent = TradeTypes.get(tradeType);
            if (!(TradeTypes.PRODUCT_PROFIT.getCode().equals(tradeType) || TradeTypes.MANAGER_SHARING.getCode().equals(tradeType))) {
                continue;
            }
            BigDecimal amount = BeanUtils.getDecimal(trade.getAmount());
            logs.info("【订单分润】交易类型={}:{},分润金额:{}", tradeType, tradeContent, amount);
            Long tradeId = trade.getTradeId();
            map.put(tradeType, amount);
            BigDecimal accountAmount = BeanUtils.getDecimal(amountMap.get(tradeType));
            logs.info("【订单分润】账户金额:{}", accountAmount);
            Assert.isTrue(tradeService.updateTradeAmount(new TradeModifyAmountBO(tradeId, amount.add(accountAmount), TradeStatus.SUCCESS.getCode(),
                    Lists.newArrayList(TradeStatus.DEPOSIT.getCode()))), "入账失败");
        }


//        BigDecimal staffAmount = BeanUtils.getDecimal(map.get(TradeTypes.PROFIT_SHARING.getCode()), BigDecimal.ZERO);

//        logs.info("【订单分润】员工:{}分润金额：{}", staffId, staffAmount);
//        Staff staffAccount = new Staff();
//        staffAccount.setId(staffId);
//        staffAccount.setFrozenAmount(staffAmount.negate());
//        staffAccount.setRemainAmount(staffAmount);
//        Assert.isTrue(staffService.updateStaffAccount(staffAccount), "员工入账失败");

        BigDecimal managerAmount = BeanUtils.getDecimal(map.get(TradeTypes.MANAGER_SHARING.getCode()));

        logs.info("【订单分润】经理用户:{}分润金额：{}", siteBelongId, managerAmount);
//        Belong updateSite = new Belong();
//        updateSite.setBelongId(siteBelongId);
//        updateSite.setFrozenAmount(managerAmount.negate());
//        updateSite.setRemainAmount(managerAmount);
//        updateSite.setUpdateBy("系统收益结算");
//        updateSite.setUpdateTime(new Date());
        Assert.isTrue(belongService.updateAccount(BelongAmountModifyBO.builder().belongId(siteBelongId).frozenAmount(managerAmount.negate())
                .remainAmount(managerAmount).build()), "网点入账失败");

        BigDecimal agentAmount = BeanUtils.getDecimal(map.get(TradeTypes.PRODUCT_PROFIT.getCode()));

        logs.info("【订单分润】代理:{}分润金额：{}", agentBelongId, agentAmount);
//        Belong updateAgent = new Belong();
//        updateAgent.setBelongId(agentBelongId);
//        updateAgent.setFrozenAmount(agentAmount.negate());
//        updateAgent.setRemainAmount(agentAmount);
//        updateAgent.setUpdateBy("系统收益结算");
//        updateAgent.setUpdateTime(new Date());

        Assert.isTrue(belongService.updateAccount(BelongAmountModifyBO.builder().belongId(agentBelongId)
                .frozenAmount(agentAmount.negate()).remainAmount(agentAmount).build()), "代理入账失败");

        OrderDO update = new OrderDO();
        update.setOrderId(orderId);
        update.setSettlement(Settlement.COMPLETED.getCode());
        Assert.isTrue(orderService.updateOrder(update), "清算失败");
    }

    /**
     * @param order 订单信息
     * @Title orderDeliveries
     * @Desc 订单交付
     * @Date 2024-05-11 16:14:40.011
     */
    public void orderDeliveries(OrderDO order) {
        logs.info("【订单发货】订单信息:{}", order);
        delivered.wechatLogistics(order);

        Long orderId = order.getOrderId();

        logs.info("【订单发货】发货成功,变更发货状态");
        OrderDO update = new OrderDO();
        update.setOrderId(orderId);
        update.setSendProduct(SendStatus.DELIVERED.getCode());
        Assert.isTrue(orderService.updateOrder(update), "发货失败");
    }

    public void handleParam(OrderParam param) {
        LoginInfo user = tokenService.getUser();
        Long belongId = user.getBelongId();
        String userType = user.getUserType();
        String userText = RoleTypes.get(userType);
        logs.info("【订单列表】当前所属ID:{},用户类型={}:{}", belongId, userType, userText);

        if (RoleTypes.AGENT.getCode().equals(userType)) {
            param.setParentId(belongId);
        }
        if (RoleTypes.SITE.getCode().equals(userType)) {
            param.setBelongId(belongId);
        }
    }

    /**
     * @param orderId 订单Id
     * @Title deleteMemberOrder
     * @Desc 顾客删除订单
     * @Date 2024-09-14 17:47:16.609
     */
    public void deleteMemberOrder(Long orderId) {
        logs.info("【顾客删除订单】订单ID:{}", orderId);
        OrderDO order = orderService.getOrderById(orderId);
        logs.info("【顾客删除订单】订单信息:{}", order);
        Assert.isTrue(BeanUtils.isNotNull(order), "未找到订单信息,删除失败");

        Integer orderStatus = order.getOrderStatus();
        String orderContent = OrderStatus.get(orderStatus);
        logs.info("【顾客删除订单】订单状态:{},状态说明:{}", orderStatus, orderContent);

        Assert.isTrue(BeanUtils.equals(orderStatus, OrderStatus.ORDER_FINISH.getCode(), OrderStatus.ORDER_CLOSED.getCode(), OrderStatus.REFUND_FINISH.getCode()), "当前状态不可操作删除订单");

        OrderDO update = new OrderDO();
        update.setOrderId(orderId);
        update.setReadStatus(ReadStatus.UNREAD.getCode());
        Assert.isTrue(orderService.updateOrder(update), "修改失败");
    }

    /**------------------------------------------ 搜索栏 ------------------------------------------*/

    /**
     * 顾客昵称匹配搜索
     *
     * @param memberName
     * @return
     */
    public List<String> searchUserName(String memberName) {
        Assert.isTrue((memberName.length() <= 15), "输入的顾客姓名不合规");
        OrderParam param = new OrderParam();
        param.setMemberName(memberName);
        param.setSearchFiled("o.member_name");
        handleParam(param);
        List<String> list = orderService.searchTableFiled(param);
        return BeanUtils.isNotNull(list) ? list : Collections.emptyList();
    }

    public List<String> searchMemberPhone(String memberPhone) {
        Assert.isTrue((memberPhone.length() <= 11), "输入的顾客手机号不合规");
        OrderParam param = new OrderParam();
        param.setMemberPhone(memberPhone);
        param.setSearchFiled("o.member_phone");
        handleParam(param);
        List<String> list = orderService.searchTableFiled(param);
        return BeanUtils.isNotNull(list) ? list : Collections.emptyList();
    }

    public List<String> searchProductPhone(String productName) {
        Assert.isTrue((productName.length() <= 15), "输入的商品名称不合规");
        OrderParam param = new OrderParam();
        param.setProductName(productName);
        param.setSearchFiled("o.product_name");
        handleParam(param);
        List<String> list = orderService.searchTableFiled(param);
        return BeanUtils.isNotNull(list) ? list : Collections.emptyList();
    }

    public List<String> searchContainerName(String containerName) {
        Assert.isTrue((containerName.length() <= 15), "输入的货柜名称不合规");
        OrderParam param = new OrderParam();
        param.setContainerName(containerName);
        param.setSearchFiled("o.container_name");
        handleParam(param);
        List<String> list = orderService.searchTableFiled(param);
        return BeanUtils.isNotNull(list) ? list : Collections.emptyList();
    }

    public List<String> searchAgentName(String agentName) {
        Assert.isTrue((agentName.length() <= 15), "输入的网点名称不合规");
        OrderParam param = new OrderParam();
        param.setAgentName(agentName);
        param.setSearchFiled("o.agent_name");
        handleParam(param);
        List<String> list = orderService.searchTableFiled(param);
        return BeanUtils.isNotNull(list) ? list : Collections.emptyList();
    }

    public List<String> searchSiteName(String siteName) {
        Assert.isTrue((siteName.length() <= 15), "输入的网点名称不合规");
        OrderParam param = new OrderParam();
        param.setSiteName(siteName);
        param.setSearchFiled("o.site_name");
        handleParam(param);
        List<String> list = orderService.searchTableFiled(param);
        return BeanUtils.isNotNull(list) ? list : Collections.emptyList();
    }

}
