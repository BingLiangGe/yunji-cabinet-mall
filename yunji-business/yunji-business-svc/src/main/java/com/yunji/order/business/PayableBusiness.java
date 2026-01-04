package com.yunji.order.business;

import com.google.common.collect.Lists;
import com.yunji.base.bo.BelongAmountModifyBO;
import com.yunji.base.domain.BelongDO;
import com.yunji.base.dto.AgentDTO;
import com.yunji.base.enums.AgentMode;
import com.yunji.base.enums.ScaleTypes;
import com.yunji.base.enums.StaffNoticeTypes;
import com.yunji.base.service.*;
import com.yunji.cabinet.bo.CabinetBO;
import com.yunji.cabinet.bo.CabinetCellUpdateBO;
import com.yunji.cabinet.business.HardwareInteract;
import com.yunji.cabinet.domain.CabinetCell;
import com.yunji.cabinet.domain.CabinetRecordsDO;
import com.yunji.cabinet.enums.CabinetEnum;
import com.yunji.cabinet.enums.CellStatus;
import com.yunji.cabinet.service.ICabinetCellService;
import com.yunji.cabinet.service.ICabinetRecordsService;
import com.yunji.cabinet.service.ICabinetService;
import com.yunji.common.base.BaseBusiness;
import com.yunji.common.constant.LogicCode;
import com.yunji.common.enums.business.StorageStatus;
import com.yunji.common.enums.business.StorageType;
import com.yunji.common.enums.business.TradeMode;
import com.yunji.common.enums.common.ErrorEnum;
import com.yunji.common.enums.common.RoleTypes;
import com.yunji.common.event.EventConstant;
import com.yunji.common.event.RedissonEventBus;
import com.yunji.common.event.entity.RedissonEvent;
import com.yunji.common.exception.ServiceException;
import com.yunji.common.model.domain.SiteDO;
import com.yunji.common.model.domain.StaffDO;
import com.yunji.common.model.domain.StaffNoticeDO;
import com.yunji.common.model.domain.SysNoticeDO;
import com.yunji.common.utils.DecimalUtils;
import com.yunji.common.utils.TimeUtils;
import com.yunji.common.utils.bean.BeanUtils;
import com.yunji.common.utils.sign.Md5Utils;
import com.yunji.common.utils.uuid.UUIDUtils;
import com.yunji.order.bo.OrderModifyStatusBO;
import com.yunji.order.bo.TradeModifyStatusBO;
import com.yunji.order.business.delay.RedissonQueue;
import com.yunji.order.convert.OrderConvert;
import com.yunji.order.domain.OrderDO;
import com.yunji.order.domain.ScaleDO;
import com.yunji.order.domain.TradeDO;
import com.yunji.order.emuns.*;
import com.yunji.order.service.OrderService;
import com.yunji.order.service.ScaleService;
import com.yunji.order.service.TradeService;
import com.yunji.storage.bo.StorageRecordsListQueryBO;
import com.yunji.storage.bo.StorageTicketSelectQueryBO;
import com.yunji.storage.business.StorageInteractBusiness;
import com.yunji.storage.domain.StorageRecordsDO;
import com.yunji.storage.domain.StorageTicketDO;
import com.yunji.storage.dto.StockDTO;
import com.yunji.storage.dto.StorageOperateDTO;
import com.yunji.storage.enums.StorageBusinessType;
import com.yunji.storage.service.IStorageRecordsService;
import com.yunji.storage.service.IStorageTicketService;
import com.yunji.system.context.SystemUtil;
import com.yunji.system.service.ISysConfigService;
import com.yunji.system.service.ISysNoticeService;
import jodd.util.ArraysUtil;
import org.springframework.stereotype.Component;
import org.springframework.transaction.TransactionStatus;
import org.springframework.transaction.support.DefaultTransactionDefinition;
import org.springframework.util.Assert;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * @Project: yunji-cabinet-mall
 * @Package: com.yunji.order.business
 * @Title: PayableBusiness
 * @Description: 支付业务处理
 * <p>
 * History:
 * Date						Version			Author			Summary
 * ========================================================================
 * 2024-04-23 13:10:12		V1.0			XiaoZhang		新建类
 */
@Component
public class PayableBusiness extends BaseBusiness {
    private static final String KEY = "ul5pXV7sxt126688";

    @Resource
    StaffService staffService;

    @Resource
    OrderService orderService;

    @Resource
    TradeService tradeService;

    @Resource
    ScaleService scaleService;

    @Resource
    ISysConfigService configService;

    @Resource
    ICabinetService cabinetService;

    @Resource
    ICabinetCellService cellService;

    @Resource
    ISysNoticeService noticeService;

    @Resource
    StaffNoticeService staffNoticeService;

    @Resource
    IStorageTicketService storageTicketService;

    @Resource
    IStorageRecordsService storageRecordsService;

    @Resource
    ICabinetRecordsService recordsService;

    @Resource
    RedissonQueue redissonQueue;

    @Resource
    AgentService agentService;

    @Resource
    SiteService siteService;

    @Resource
    BelongService belongService;

    @Resource
    StorageInteractBusiness interactBusiness;

    @Resource
    HardwareInteract interact;

    /**
     * @Title buildTrade
     * @Desc 构建交易信息
     * @Date 2024-04-13 14:28:28
     * @Param order 订单信息
     * @Param amount 订单金额
     * @Param tradeType 交易类型
     * @Param payType 支付类型
     * @Param tradeStatus 支付状态
     * @Return Trade 交易信息
     */
    private TradeDO buildTrade(OrderDO order, BigDecimal amount, Integer tradeType, Integer payType, Integer tradeStatus) {
        TradeDO trade = new TradeDO();
        BeanUtils.clone(order, trade);
        String tradeCode = UUIDUtils.quickUUID();
        trade.setTradeCode(tradeCode);
        trade.setAmount(amount);
        trade.setPayType(payType);
        trade.setTradeStatus(tradeStatus);
        trade.setTradeType(tradeType);
        trade.setTradeMode(TradeMode.ORDER.getCode());
        return trade;
    }

    /**
     * @Title sendMessage
     * @Desc 处理货柜补货信息
     * @Date 2024-04-13 14:27:40
     * @Param order 订单信息
     */
    private void sendMessage(OrderDO order) {
        Long containerId = order.getContainerId();
        int remain = cellService.getRemainProduct(containerId);
        Integer threshold = BeanUtils.getInteger(configService.selectConfigByKey("sys.container.num"), remain);
        logs.info("【购买商品】{}货柜当前数量{}阈值{}", containerId, remain, threshold);
        if (remain > threshold) {
            return;
        }
        SysNoticeDO notice = new SysNoticeDO();

        BeanUtils.copyExcludeBase(order, notice);

        // 查询当前还有商品的货柜
        // 找到有商品的格子
        Long cabinetId = order.getContainerId();
        logs.info("【购买商品】商品所在货柜ID:{}", cabinetId);
        CabinetBO bo = cabinetService.select(cabinetId);
        Assert.isTrue(BeanUtils.isNotNull(bo), "未找到货柜格子信息");


        List<CabinetCell> cells = bo.getCellList();
        Assert.isTrue(BeanUtils.isNotNull(cells), "找不到货柜商品信息");

        List<Integer> ordinals = cells.stream().filter(cell -> cell.getStatus() == 1).map(CabinetCell::getOrdinal).collect(Collectors.toList());
        //将格子序号转为数组
        Integer[] array1 = ordinals.toArray(new Integer[0]);
        notice.setNoticeTitle("货柜售卖提醒");
        notice.setNoticeType("1");
        notice.setNoticeContent(order.getOrdinal() + "号货柜," + order.getProductName() + "已售卖,请及时补货");
        notice.setCreateBy("system");
        notice.setCurrentOrdinal(ArraysUtil.toString(array1));
        notice.setEmptyCellNums(cells.size() - ordinals.size());
        noticeService.insertNotice(notice);

        Long staffId = order.getStaffId();
        logs.info("【购买商品】货柜管理员工:{}", staffId);
        // 将消息存到当前经理用户的所有员工

        Long managerId = order.getManagerId();
        logs.info("【购买商品】货柜管理经理用户:{}", managerId);
        //获取代理员工列表
        List<StaffDO> staffList = staffService.listByManagerId(managerId);
        logs.info("【购买商品】货柜管理经理底下员工信息：{}", staffList);
        List<StaffNoticeDO> staffNotices = new ArrayList<>();

        for (StaffDO param : staffList) {
            StaffNoticeDO staffNotice = new StaffNoticeDO();
            staffNotice.setStaffId(param.getId());
            staffNotice.setNoticeId(notice.getNoticeId());
            staffNotice.setMessageType(StaffNoticeTypes.SELL.getCode());
            staffNotice.setAgentId(order.getAgentId());
            staffNotice.setSiteId(order.getSiteId());
            staffNotice.setManagerId(managerId);
            staffNotice.setCreateTime(TimeUtils.getNowDate());
            staffNotice.setUserType(RoleTypes.STAFF.getCode());
            staffNotice.setReadStatus(0);
            staffNotice.setStatus(0);
            staffNotices.add(staffNotice);
        }
        Assert.isTrue(staffNoticeService.saveBatch(staffNotices), "新增失败");
    }

    /**
     * @Title handleCabinet
     * @Desc 处理智能柜下发指令
     * @Date 2024-04-13 14:26:59
     * @Param order 订单信息
     */
    private void handleCabinet(OrderDO order) {
        CabinetRecordsDO records = new CabinetRecordsDO();
        BeanUtils.clone(order, records);
        String imei = order.getChipImei();
        Integer ordinal = order.getOrdinal();
        logs.info("【购买商品】{}机柜{}格子", imei, ordinal);
        Long containerId = order.getContainerId();
        logs.info("【购买商品】货柜{}格子置空", containerId);
        logs.info("【购买商品】记录开柜日志");
        records.setOperateType(CabinetEnum.HEALTHY.getCode());
        records.setBelongId(order.getBelongId());
        records.setUserId(order.getMemberId());
        records.setUserName(order.getMemberName());
        records.setPhone(order.getMemberPhone());
        records.setUserType(RoleTypes.USER.getCode());
        records.setQrcode(order.getQrCode());
        records.setAction(0);
        records.setOrdinal(ordinal);
        records.setContainerId(containerId);
        records.setOrdinalStatus(CellStatus.UNABLE.getCode());
        records.setSiteId(order.getSiteId());
        records.setSiteName(order.getSiteName());
        records.setManagerId(order.getManagerId());
        records.setManagerName(order.getManagerName());
        records.setAgentId(order.getAgentId());
        records.setAgentName(order.getAgentName());
        records.setProductId(order.getProductId());
        records.setProductName(order.getProductName());
        records.setDiscountPrice(order.getOnSalePrice());
        records.setPrice(order.getSalePrice());
        records.setOperateTime(TimeUtils.getNowDate());
        boolean result = false;
        TransactionStatus cabinetStatus = transaction.getTransaction(new DefaultTransactionDefinition());
        logs.info("【购买商品】========开启货柜处理事务========");
        try {
            String build = ordinal + "=1," + imei + ",";
            String hash = Md5Utils.hash(build + KEY);
            String data = build + hash;
            records.setOperateParam(data);
            String messageId = Md5Utils.generateRandomstring();
            records.setMessageId(messageId);
            if (!interact.cabinetStatus(imei)) {
                logs.error("【购买商品】订单下单设备不在线:{}", order.getOrderCode());
                throw new ServiceException("订单下单设备不在线:" + imei);
            }
            interact.openCell(imei, ordinal);
            CabinetCellUpdateBO cell = new CabinetCellUpdateBO();
            // 设置格子商品为空
            cell.setStatus(CellStatus.UNABLE.getCode());
            cell.setOrdinal(ordinal);
            cell.setContainerId(containerId);
            Assert.isTrue(cellService.update(cell), "货柜格子处理失败");
            Long orderId = order.getOrderId();
            OrderDO update = new OrderDO();
            update.setOrderId(orderId);
            update.setOpenCabinet(OpenStatus.OPENED.getCode());
            Assert.isTrue(orderService.updateOrder(update), "订单货柜开柜状态记录失败");
            logs.info("【购买商品】========提交货柜处理事务========");
            transaction.commit(cabinetStatus);
            result = true;
        } catch (Exception e) {
            logs.error("【购买商品】业务处理失败:", e);
            logs.info("【购买商品】========回滚货柜处理事务========");
            transaction.rollback(cabinetStatus);
        } finally {
            recordsService.create(records);
        }
    }

    /**
     * @param trade 交易信息
     * @return Order 订单信息
     * @Title handleTrade
     * @Desc 处理订单交易
     * @Date 2024-04-23 09:17:43.057
     */
    public OrderDO handleTrade(TradeDO trade) {
        String orderCode = trade.getOrderCode();
        OrderDO order = orderService.getOrderByCode(orderCode);
        logs.info("【购买商品】订单流水号:{}信息[{}]", orderCode, order);
        Assert.isTrue(BeanUtils.isNotNull(order), "未找到订单信息");

        Integer orderStatus = order.getOrderStatus();
        Integer tradeStatus = trade.getTradeStatus();
        String orderContent = OrderStatus.get(orderStatus);
        String tradeContent = TradeStatus.get(tradeStatus);
        logs.info("【购买商品】订单状态={}:{},交易状态={}:{}", orderStatus, orderContent, tradeStatus, tradeContent);
        if (Objects.equals(OrderStatus.ORDER_FINISH.getCode(), orderStatus)) {
            logs.info("【购买商品】订单已处理{}", order.getOrderId());
            return order;
        }

        BigDecimal actualAmount = order.getActualAmount();
        logs.info("【购买商品】支付金额:{}", actualAmount);

        logs.info("【购买商品】1、处理代理费用");
        Long agentId = order.getAgentId();
        AgentDTO agent = agentService.select(agentId);
        Assert.isTrue(BeanUtils.isNotNull(agent), "未找到代理信息");
        Long agentBelongId = agent.getBelongId();
        Assert.isTrue(BeanUtils.isNotNull(agentBelongId), "未找到代理所属唯一标识");
        BelongDO agentBelong = belongService.getById(agentBelongId);
        Assert.isTrue(BeanUtils.isNotNull(agentBelong), "未找到代理所属信息");

        Long siteId = order.getSiteId();
        logs.info("【购买商品】网点ID:{}", siteId);
        SiteDO site = siteService.getById(siteId);
        Assert.isTrue(BeanUtils.isNotNull(site), "未找到网点信息");
        Long siteBelongId = site.getBelongId();
        logs.info("【购买商品】网点所属ID:{}", siteBelongId);
        Assert.isTrue(BeanUtils.isNotNull(siteBelongId), "未找到网点所属唯一标识");
        BelongDO siteBelong = belongService.getById(siteBelongId);
        Assert.isTrue(BeanUtils.isNotNull(siteBelong), "未找到网点所属信息");


        BigDecimal platformScale = agent.getPlatformScale();
        BigDecimal agentScale = agent.getAgentScale();
        logs.info("【购买商品】平台代理比例:{},代理商比例:{}", platformScale, agentScale);

        BigDecimal decimal = BeanUtils.isNotNull(agentScale) ? agentScale : BigDecimal.ZERO;

        BigDecimal agentAmount = actualAmount.multiply(decimal).divide(new BigDecimal(100), 4, RoundingMode.DOWN);
        logs.info("【购买商品】代理收益金额:{}", agentAmount);

        //经理用户分成
        logs.info("【购买商品】2、处理经理用户分成");
        Integer managerScaleType = siteBelong.getScaleType();
        BigDecimal managerScale = siteBelong.getScaleRatio();
        String managerScaleContent = ScaleTypes.get(managerScaleType);

        BigDecimal managerAmount = BigDecimal.ZERO;
        if (BeanUtils.equals(managerScaleType, ScaleTypes.RATIO.getCode(), ScaleTypes.CONTRACT.getCode())) {
            decimal = BeanUtils.isNotNull(managerScale) ? managerScale : BigDecimal.ZERO;
            managerAmount = actualAmount.multiply(decimal).divide(new BigDecimal(100), 4, RoundingMode.DOWN);
        }

        logs.info("【购买商品】经理用户分成方式{}：{}比例/金额:{}", managerScaleType, managerScaleContent, managerAmount);
        logs.info("【购买商品】经理用户分成金额:{}", managerAmount);

        logs.info("【购买商品】3、处理商品收益");

        Integer agentMode = agentBelong.getAgentMode();
        String agentText = AgentMode.get(agentMode);
        logs.info("【购买商品】代理商分润方式={}:{}", agentMode, agentText);
        BigDecimal platformAmount = BigDecimal.ZERO;
        if (BeanUtils.equals(AgentMode.SELF_SUPPORT.getCode(), agentMode)) {
            platformAmount = actualAmount.subtract(agentAmount).subtract(managerAmount);
            logs.info("【购买商品】自营模式平台代理金额：{}", platformAmount);
        }
        if (BeanUtils.equals(AgentMode.AGENT_SUPPORT.getCode(), agentMode)) {
            decimal = BeanUtils.isNotNull(platformScale) ? platformScale : BigDecimal.ZERO;
            platformAmount = actualAmount.multiply(decimal).divide(new BigDecimal(100), 4, RoundingMode.DOWN);
            logs.info("【商品购买】合作模式平台代理金额：{}", platformAmount);
            agentAmount = actualAmount.subtract(platformAmount).subtract(managerAmount);
        }

        Integer payType = PayTypes.REVENUE.getCode();
        String payContent = PayTypes.get(payType);
        logs.info("【购买商品】支付类型={}:{}", payType, payContent);


        ScaleDO scale = new ScaleDO();
        scale.setOrderId(order.getOrderId());
        scale.setTradeId(trade.getTradeId());
        scale.setTotalAmount(order.getTotalAmount());
        scale.setActualAmount(order.getActualAmount());

        scale.setManagerId(site.getId());
        scale.setManagerName(site.getSiteName());
        scale.setManagerScaleType(managerScaleType);
        scale.setManagerScaleAmount(managerScale);
        scale.setManagerAmount(managerAmount);
        scale.setManagerAccountAmount(siteBelong.getRemainAmount());

        scale.setAgentScaleAmount(agentScale);
        scale.setAgentId(agentId);
        scale.setAgentName(agent.getAgentName());
        scale.setAgentAmount(agentAmount);
        scale.setPlatformAmount(platformAmount);
        scale.setAgentAccountAmount(agentBelong.getRemainAmount());
        Assert.isTrue(scaleService.createScale(scale), "记录分润信息成功");

        Assert.isTrue(!DecimalUtils.more(agentAmount.add(managerAmount), actualAmount), "处理分润失败");

        // 平台直接支付成功
        TradeDO platformTrade = buildTrade(order, platformAmount, TradeTypes.AGENT_COSTING.getCode(), payType, TradeStatus.SUCCESS.getCode());
        platformTrade.setScaleType(ScaleTypes.RATIO.getCode());
        platformTrade.setScaleAmount(platformScale);
        logs.info("【购买商品】平台交易信息:{}", platformTrade);
        // 代理商和员工支付T+1 转入冻结金额池
        Integer status = TradeStatus.DEPOSIT.getCode();
        String content = TradeStatus.get(status);
        logs.info("【购买商品】员工代理商交易状态={}:{}", status, content);

        TradeDO managerTrade = buildTrade(order, managerAmount, TradeTypes.MANAGER_SHARING.getCode(), payType, status);
        managerTrade.setUserId(site.getId());
        managerTrade.setNickName(site.getSiteName());
        managerTrade.setUserType(RoleTypes.SITE.getCode());
        managerTrade.setPhone(site.getSiteTel());
        managerTrade.setScaleType(managerScaleType);
        managerTrade.setScaleAmount(managerScale);
        logs.info("【购买商品】经理用户交易信息:{}", managerTrade);

        TradeDO agentTrade = buildTrade(order, agentAmount, TradeTypes.PRODUCT_PROFIT.getCode(), payType, status);
        agentTrade.setUserId(agentId);
        agentTrade.setNickName(agent.getAgentName());
        agentTrade.setPhone(agent.getAgentTel());
        agentTrade.setUserType(RoleTypes.AGENT.getCode());
        agentTrade.setScaleType(ScaleTypes.RATIO.getCode());
        agentTrade.setScaleAmount(agentScale);
        logs.info("【购买商品】代理交易信息:{}", agentTrade);

        TransactionStatus orderTransaction = transaction.getTransaction(new DefaultTransactionDefinition());
        logs.info("【购买商品】========开启订单处理事务========");
        boolean result = Boolean.FALSE;
        try {

            logs.info("【购买商品】4、更新经理用户金额");
//            Belong siteAccount = new Belong();
//            siteAccount.setBelongId(siteBelongId);
//            siteAccount.setEarnAmount(managerAmount);
//            siteAccount.setFrozenAmount(managerAmount);
//            siteAccount.setUpdateBy("系统收益结算");
//            siteAccount.setUpdateTime(new Date());
            Assert.isTrue(belongService.updateAccount(BelongAmountModifyBO.builder().belongId(siteBelongId)
                    .frozenAmount(managerAmount).earnAmount(managerAmount).build()), "经理用户入账失败");

            logs.info("【购买商品】5、更新代理金额");
//            Belong agentAccount = new Belong();
//            agentAccount.setBelongId(agentBelongId);
//            agentAccount.setEarnAmount(agentAmount);
//            agentAccount.setFrozenAmount(agentAmount);
//            agentAccount.setUpdateBy("系统收益结算");
//            agentAccount.setUpdateTime(new Date());
            Assert.isTrue(belongService.updateAccount(BelongAmountModifyBO.builder().belongId(agentBelongId)
                    .frozenAmount(agentAmount).earnAmount(agentAmount).build()), "代理入账失败");

            logs.info("【购买商品】6、记录分成交易信息");
            // 添加平台代理交易
            Assert.isTrue(tradeService.createTrade(platformTrade), "平台抽成失败");
            // 添加经理用户分成交易
            Assert.isTrue(tradeService.createTrade(managerTrade), "经理用户分佣失败");
            // 添加代理商品收益
            Assert.isTrue(tradeService.createTrade(agentTrade), "代理收益失败");

            Long tradeId = trade.getTradeId();
            logs.info("【购买商品】交易{}状态修改为支付成功", tradeId);
            tradeService.updateTradeStatus(new TradeModifyStatusBO(tradeId, TradeStatus.SUCCESS.getCode(), Lists.newArrayList(tradeStatus)));
            Long orderId = trade.getOrderId();
            logs.info("【购买商品】订单{}状态修改为支付成功", orderId);
            orderService.updateOrderStatus(new OrderModifyStatusBO(orderId, OrderStatus.ORDER_FINISH.getCode(), Lists.newArrayList(orderStatus)));
            logs.info("【购买商品】========提交订单处理事务========");
            transaction.commit(orderTransaction);
            result = Boolean.TRUE;
        } catch (Exception e) {
            logs.info("【购买商品】购买失败", e);
            logs.info("【购买商品】========回滚订单处理事务========");
            transaction.rollback(orderTransaction);
        }
        Assert.isTrue(result, "购买失败");
        return order;
    }

    /**
     * @param order 订单交易信息
     * @Title handleStock
     * @Desc 处理购买订单库存
     * @Date 2024-09-14 14:55:27.779
     */
    public void handleStock(OrderDO order) {
        Long orderId = order.getOrderId();
        String orderCode = order.getOrderCode();
        logs.info("【回调销售出库】订单ID:{},订单编号:{}", orderId, orderCode);

        StorageTicketDO vo = storageTicketService.select(StorageTicketSelectQueryBO.builder().businessId(orderId).businessCode(orderCode).build());
        Assert.isTrue(BeanUtils.isNotNull(vo), ErrorEnum.BUSINESS_812020.getText());

        Integer storageStatus = vo.getStorageStatus();
        logs.info("【回调销售出库】单据状态:{}", storageStatus);
        Assert.isTrue(Objects.equals(StorageStatus.WAIT_STORAGE.getCode(), storageStatus), "当前状态不可进行库存操作");

        //库存操作参数
        StorageOperateDTO operateDTO = new StorageOperateDTO();
        List<StockDTO> dtoList = new ArrayList<>();
        operateDTO.setBelongId(order.getBelongId());
        operateDTO.setStorageType(StorageType.OUT_STORAGE.getCode());
        operateDTO.setBusinessType(StorageBusinessType.SALES_BUSINESS.getCode());
        operateDTO.setBusinessCode(orderCode);

        Long ticketId = vo.getTicketId();
        logs.info("【回调销售出库】出入库单据ID:{}", ticketId);

        StorageRecordsListQueryBO recordsParam = new StorageRecordsListQueryBO();
        recordsParam.setTicketId(ticketId);
        List<StorageRecordsDO> recordsList = storageRecordsService.search(recordsParam);
        for (StorageRecordsDO storageRecordsVO : recordsList) {
            StockDTO stockDTO = new StockDTO();
            stockDTO.setProductId(storageRecordsVO.getProductId());
            stockDTO.setActualQuantity(storageRecordsVO.getExpectQuantity());
            dtoList.add(stockDTO);
        }
        operateDTO.setList(dtoList);
        interactBusiness.operateStorage(operateDTO);

        StorageTicketDO update = new StorageTicketDO();
        update.setTicketId(ticketId);
        update.setUseStatus(LogicCode.NO);
        update.setStorageStatus(StorageStatus.ALREADY_STORAGE.getCode());
        Assert.isTrue(storageTicketService.updateStorageTicket(update), "修改失败");
    }


    /**
     * @param trade 交易信息
     * @Title tradeProcess
     * @Desc 交易处理统一入口
     * @Date 2024-04-23 09:18:15.712
     */
    public void callback(TradeDO trade) {
        OrderDO order = handleTrade(trade);
        logs.info("【购买商品】处理货柜信息");
        handleCabinet(order);
        redissonQueue.setScaleQueue(order);
        logs.info("【购买商品】处理补货信息");
        sendMessage(order);
        logs.info("【购买商品】延时处理发货信息");
        redissonQueue.setDeliveredQueue(order);
        try {
            logs.info("【购买商品】处理库存信息");
            handleStock(order);
            SystemUtil.springThreadPool().execute(() -> {
                RedissonEventBus.getInstance().publishAsync(new RedissonEvent<>(EventConstant.ORDER_VISUAL_QUEUE_KEY,
                        OrderConvert.convertQueueDTO(order)));
            });
        } catch (Exception e) {
            logs.error("PayableBusiness callback ", e);
        }
        // 同步微信无法找到对应支付订单
        // 11、释放货柜格子锁
        // 13、释放代理账户锁
        // 12、释放员工账户锁
        // 14、释放订单处理锁
    }
}