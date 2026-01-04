package com.yunji.aggregate.service;

import cn.hutool.core.lang.Pair;
import com.alibaba.fastjson2.util.DateUtils;
import com.yunji.aggregate.cache.AggregateCache;
import com.yunji.aggregate.convert.AggregateParamConvert;
import com.yunji.aggregate.convert.StatisticsDataConvert;
import com.yunji.aggregate.mapper.IAnalysisComplexMapper;
import com.yunji.aggregate.mapper.IAnalysisSimpleMapper;
import com.yunji.aggregate.model.dto.analysis.*;
import com.yunji.aggregate.model.dto.base.AllianceCountParam;
import com.yunji.aggregate.model.dto.base.AuditCountParam;
import com.yunji.aggregate.model.dto.base.ProductAgentCountParam;
import com.yunji.aggregate.model.dto.container.FillCargoParam;
import com.yunji.aggregate.model.dto.product.ScanProductParam;
import com.yunji.aggregate.model.dto.stock.StatisticsDataParam;
import com.yunji.aggregate.model.vo.analysis.*;
import com.yunji.aggregate.model.vo.container.CabinetCellVO;
import com.yunji.aggregate.model.vo.container.FillCargoContainerVO;
import com.yunji.aggregate.model.vo.container.FillCargoProductVO;
import com.yunji.aggregate.model.vo.product.ScanProductVO;
import com.yunji.common.base.BaseBusiness;
import com.yunji.common.constant.LogicCode;
import com.yunji.common.enums.business.*;
import com.yunji.common.enums.common.ErrorEnum;
import com.yunji.common.enums.common.RoleTypes;
import com.yunji.common.model.domain.StaffDO;
import com.yunji.common.model.dto.LoginInfo;
import com.yunji.common.utils.DecimalUtils;
import com.yunji.common.utils.TimeUtils;
import com.yunji.common.utils.bean.BeanUtils;
import com.yunji.system.context.SystemContext;
import org.springframework.stereotype.Component;
import org.springframework.util.Assert;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.time.temporal.TemporalAdjusters;
import java.util.*;
import java.util.stream.Collectors;

/**
 * @version 1.0
 * @Project yunji-cabinet-mall
 * @Package com.yunji.user.business
 * @FileName AnalysisBusiness.java
 * @Copyright Copyright © 2024 云集互联. All Rights Reserved
 * Company		com
 * @CreateTime 2024-06-04 14:33:38
 * @Description 交易数据
 * @Modification Author                    History Time			Version				Description
 * --------------------------------------------------------------------------------
 * xiaozhang0803@163.com	2024-06-04 14:33:38		1.0					1.0 Version
 * @since JDK 1.8.0_202
 */
@Component
public class AnalysisService extends BaseBusiness {

    @Resource
    private IAnalysisComplexMapper complexMapper;

    @Resource
    private IAnalysisSimpleMapper simpleMapper;


    private static final String BEGIN_DAY = "beginDay";

    private static final String CLOSE_DAY = "closeDay";

    // 首页商品销售条数限制
    private static final Integer ITEM_LIMIT = 14;

    // 首页商品销售多余数据统一名称
    private static final String OTHER = "其他";

    // 销售统计列表
    private static final String SALE_LIST = "saleList";

    // 收益统计列表
    private static final String EARN_LIST = "earnList";


    /**
     * @param cabinetParam 过滤参数
     * @Title fillCargoContainerList
     * @Desc 获取补货货柜信息列表
     * @Date 2024-09-20 09:45:52.828
     * @Return List<FillCargoContainerVO>
     */
    public List<FillCargoContainerVO> getCargoContainerList(FillCargoParam cabinetParam) {
        List<FillCargoContainerVO> list = complexMapper.fillCargoContainerList(cabinetParam);
        List<Long> cabinetIds = list.stream().map(FillCargoContainerVO::getContainerId).collect(Collectors.toList());
        List<CabinetCellVO> cells = complexMapper.getCellsById(cabinetIds);
        Map<Long, Integer> cabinetCount = new HashMap<>();
        Map<Long, List<CabinetCellVO>> cabinetCell = new HashMap<>();
        Map<Long, Date> cabinetDate = new HashMap<>();
        cells.forEach(c -> {
            Long cabinetId = c.getContainerId();
            cabinetCell.computeIfAbsent(cabinetId, k -> new ArrayList<>()).add(c);
            if (Objects.equals(LogicCode.NO, c.getStatus())) {
                int count = cabinetCount.containsKey(cabinetId) ? cabinetCount.get(cabinetId) + 1 : 1;
                cabinetCount.put(cabinetId, count);

                Date time = cabinetDate.containsKey(cabinetId) ? (cabinetDate.get(cabinetId).compareTo(c.getStatusUpdateTime()) > 0
                        ? cabinetDate.get(cabinetId) : c.getStatusUpdateTime()) : c.getStatusUpdateTime();
                cabinetDate.put(cabinetId, time);
            }
        });

        for (FillCargoContainerVO vo : list) {
            Long cabinetId = vo.getContainerId();
            if (cabinetCell.containsKey(cabinetId)) {
                vo.setCells(cabinetCell.get(cabinetId));
                vo.setOfflineTime(cabinetDate.get(cabinetId));
            }
            int count = cabinetCount.getOrDefault(cabinetId, 0);
            vo.setNums(count);
        }
        return list;
    }

    /**
     * @param cabinetParam 过滤参数
     * @Title fillCargoContainerList
     * @Desc 获取补货商品信息列表
     * @Date 2024-09-20 09:45:52.828
     * @Return List<FillCargoContainerVO>
     */
    public List<FillCargoProductVO> getCargoProductList(FillCargoParam cabinetParam) {
        List<FillCargoProductVO> list = complexMapper.fillCargoProductList(cabinetParam);
        for (FillCargoProductVO fillCargoProductVO : list) {
            cabinetParam.setProductId(fillCargoProductVO.getProductId());
            List<FillCargoContainerVO> containerVOList = complexMapper.searchFillCargoList(cabinetParam);
            fillCargoProductVO.setList(containerVOList);
        }
        return list;
    }
    /*-------------------------------------------------管理端--------------------------------------------------------*/

    /**
     * @Title todayData
     * @Desc 获取当日数据
     * @Date 2024-09-02 17:05:53.506
     * @Return HomeCurrentData 订单数据
     */
    public HomeCurrentVO todayData() {
        LoginInfo user = SystemContext.getUser();
        String userType = user.getUserType();
        Long belongId = user.getBelongId();
        logs.info("【获取当日数据】当前登录用户类型:{},当前用户所属ID:{}", userType, belongId);

        HomeDataParam param = new HomeDataParam();
        if (Objects.equals(RoleTypes.PLATE.getCode(), userType)) {
            param.setEarnType(TradeTypes.AGENT_COSTING.getCode());
        } else if (Objects.equals(RoleTypes.AGENT.getCode(), userType)) {
            param.setParentId(belongId);
            param.setEarnType(TradeTypes.PRODUCT_PROFIT.getCode());
        } else {
            param.setBelongId(belongId);
            param.setEarnType(TradeTypes.MANAGER_SHARING.getCode());
        }

        // 今日销售总额
        BigDecimal orderAmount = simpleMapper.countOrderAmount(param);

        // 今日销售笔数
        Integer orderNums = simpleMapper.countOrderNums(param);

        // 今日销售收益
        BigDecimal orderEarns = complexMapper.countOrderEarns(param);

        // 今日售后笔数
        Integer orderRefund = simpleMapper.countOrderRefund(param);

        HomeCurrentVO data = new HomeCurrentVO();
        data.setOrderAmount(orderAmount);
        data.setOrderNums(orderNums);
        data.setOrderEarns(orderEarns);
        data.setOrderRefund(orderRefund);
        return data;
    }

    /**
     * @Title saleTrend
     * @Desc 销售走势图
     * @Date 2024-09-03 14:25:53.865
     * @Return Object
     */
    public List<SaleTrendVO> saleTrend(Integer trendType) {
        LoginInfo user = SystemContext.getUser();
        String userType = user.getUserType();
        Long belongId = user.getBelongId();
        logs.info("【销售走势图】当前登录用户类型:{},当前用户所属ID:{}", userType, belongId);
        Map<String, LocalDate> timeMap = handleTime(trendType);
        LocalDate beginDay = timeMap.get(BEGIN_DAY);
        LocalDate closeDay = timeMap.get(CLOSE_DAY);
        LocalDateTime min = TimeUtils.getMinDay(beginDay);
        LocalDateTime max = TimeUtils.getMaxDay(closeDay);
        HomeDataParam param = new HomeDataParam();
        param.setTrendType(trendType);
        List<SaleTrendVO> list;
        List<SaleTrendVO> trendList;
        if (Objects.equals(RoleTypes.PLATE.getCode(), userType) && !Objects.equals(TrendType.RECENT_YEAR.getCode(), trendType)) {
            list = simpleMapper.countAdminTrendOfDay(min, max);
        } else if (Objects.equals(RoleTypes.PLATE.getCode(), userType) && Objects.equals(TrendType.RECENT_YEAR.getCode(), trendType)) {
            list = simpleMapper.countAdminTrendOfMonth(min, max);
        } else if (Objects.equals(TrendType.RECENT_YEAR.getCode(), trendType)) {
            list = simpleMapper.countSaleTrendOfMonth(param, min, max);
        } else {
            list = simpleMapper.countSaleTrendOfDay(param, min, max);
        }
        StatsDTO dto = new StatsDTO();
        dto.setBeginDay(beginDay);
        dto.setCloseDay(closeDay);
        dto.set(SALE_LIST, list);
        if (Objects.equals(TrendType.RECENT_YEAR.getCode(), trendType)) {
            dto.setStatsType(StatsType.MONTH.getCode());
            trendList = addSaleTrend(dto);
        } else {
            dto.setStatsType(StatsType.DAY.getCode());
            trendList = addSaleTrend(dto);
        }
        return trendList;
    }


    /**
     * @param trendType 趋势类型
     * @Title earnTrend
     * @Desc 收益趋势图
     * @Date 2024-09-03 16:56:44.117
     * @Return List<EarnTrend>
     */
    public Map<String, List<EarnTrendVO>> earnTrend(Integer trendType) {
        Map<String, List<EarnTrendVO>> map = new HashMap<>();

        LoginInfo user = SystemContext.getUser();
        String userType = user.getUserType();
        Long belongId = user.getBelongId();
        logs.info("【收益趋势图】当前登录用户类型:{},当前用户所属ID:{}", userType, belongId);

        Map<String, LocalDate> timeMap = handleTime(trendType);
        LocalDate beginDay = timeMap.get(BEGIN_DAY);
        LocalDate closeDay = timeMap.get(CLOSE_DAY);
        LocalDateTime min = TimeUtils.getMinDay(beginDay);
        LocalDateTime max = TimeUtils.getMaxDay(closeDay);

        HomeDataParam siteParam = new HomeDataParam();
        siteParam.setEarnType(TradeTypes.MANAGER_SHARING.getCode());
        if (Objects.equals(RoleTypes.SITE.getCode(), userType)) {
            siteParam.setBelongId(belongId);
        }
        siteParam.setTrendType(trendType);

        HomeDataParam agentParam = new HomeDataParam();
        agentParam.setEarnType(TradeTypes.PRODUCT_PROFIT.getCode());
        if (Objects.equals(RoleTypes.AGENT.getCode(), userType)) {
            agentParam.setParentId(belongId);
        }
        agentParam.setTrendType(trendType);

        HomeDataParam adminParam = new HomeDataParam();
        adminParam.setEarnType(TradeTypes.AGENT_COSTING.getCode());
        adminParam.setTrendType(trendType);

        List<EarnTrendVO> adminList;
        List<EarnTrendVO> agentList;
        List<EarnTrendVO> siteList;

        List<EarnTrendVO> siteResponse;
        List<EarnTrendVO> agentResponse;
        List<EarnTrendVO> adminResponse;

        StatsDTO dto = new StatsDTO();
        dto.setCloseDay(closeDay);
        dto.setBeginDay(beginDay);

        if (Objects.equals(TrendType.RECENT_YEAR.getCode(), trendType)) {
            siteList = complexMapper.countOrderEarnsOfMonth(siteParam, min, max);
            agentList = complexMapper.countOrderEarnsOfMonth(agentParam, min, max);
            adminList = complexMapper.countOrderEarnsOfMonth(adminParam, min, max);

            dto.setStatsType(StatsType.MONTH.getCode());
            dto.set(EARN_LIST, siteList);
            siteResponse = addEarnTrend(dto);
            dto.set(EARN_LIST, agentList);
            agentResponse = addEarnTrend(dto);
            dto.set(EARN_LIST, adminList);
            adminResponse = addEarnTrend(dto);

        } else {
            siteList = complexMapper.countOrderEarnsOfDay(siteParam, min, max);
            agentList = complexMapper.countOrderEarnsOfDay(agentParam, min, max);
            adminList = complexMapper.countOrderEarnsOfDay(adminParam, min, max);

            dto.setStatsType(StatsType.DAY.getCode());
            dto.set(EARN_LIST, siteList);
            siteResponse = addEarnTrend(dto);
            dto.set(EARN_LIST, agentList);
            agentResponse = addEarnTrend(dto);
            dto.set(EARN_LIST, adminList);
            adminResponse = addEarnTrend(dto);
        }

        if (Objects.equals(RoleTypes.SITE.getCode(), userType)) {
            map.put(RoleTypes.SITE.getCode(), siteResponse);
        } else if (Objects.equals(RoleTypes.AGENT.getCode(), userType)) {
            map.put(RoleTypes.AGENT.getCode(), agentResponse);
        } else {
            map.put(RoleTypes.SITE.getCode(), siteResponse);
            map.put(RoleTypes.AGENT.getCode(), agentResponse);
            map.put(RoleTypes.PLATE.getCode(), adminResponse);
        }

        return map;
    }

    /**
     * @param trendType 趋势类型
     * @Title amountRatio
     * @Desc 商品销售额占比
     * @Date 2024-09-04 14:28:13.729
     * @Return List<ProductRatio>
     */
    public List<ProductRatioVO> amountRatio(Integer trendType, Integer ratioType) {
        LoginInfo user = SystemContext.getUser();
        String userType = user.getUserType();
        Long belongId = user.getBelongId();
        logs.info("【商品销售额占比】当前登录用户类型:{},当前用户所属ID:{}", userType, belongId);

        Map<String, LocalDate> timeMap = handleTime(trendType);
        LocalDate beginDay = timeMap.get(BEGIN_DAY);
        LocalDate closeDay = timeMap.get(CLOSE_DAY);
        LocalDateTime min = TimeUtils.getMinDay(beginDay);
        LocalDateTime max = TimeUtils.getMaxDay(closeDay);

        HomeDataParam param = new HomeDataParam();
        if (Objects.equals(RoleTypes.AGENT.getCode(), userType)) {
            param.setParentId(belongId);
        }
        if (Objects.equals(RoleTypes.SITE.getCode(), userType)) {
            param.setBelongId(belongId);
        }

        List<ProductRatioVO> ratioList;
        if (Objects.equals(RatioType.SALES.getCode(), ratioType)) {
            ratioList = simpleMapper.salesOfProducts(param, min, max);
        } else {
            ratioList = simpleMapper.countOfProducts(param, min, max);
        }


        if (BeanUtils.isNotNull(ratioList) && ratioList.size() > ITEM_LIMIT) {
            ProductRatioVO other = new ProductRatioVO();
            BigDecimal otherAmount = BigDecimal.ZERO;
            int otherCount = 0;
            for (int i = ITEM_LIMIT; i < ratioList.size() - 1; i++) {
                otherAmount = otherAmount.add(ratioList.get(i).getProductAmount());
                otherCount = otherCount + ratioList.get(i).getProductCount();
            }
            other.setProductAmount(otherAmount);
            other.setProductCount(otherCount);
            other.setProductName(OTHER);
            ratioList = ratioList.stream().limit(ITEM_LIMIT).collect(Collectors.toList());
            ratioList.add(other);
        }

        return ratioList;
    }

    /**
     * @Title awaitHandle
     * @Desc 待处理事项
     * @Date 2024-09-06 09:24:23.043
     * @Return AwaitHandleData
     */
    public AwaitHandleVO awaitHandle() {
        LoginInfo user = SystemContext.getUser();
        String userType = user.getUserType();
        Long belongId = user.getBelongId();
        logs.info("【待处理事项】当前登录用户类型:{},当前用户所属ID:{}", userType, belongId);

        // 统计售后待审核
        RefundCountParam refundParam = new RefundCountParam();
        refundParam.setApplyStatus(1);
        Integer refundNums = simpleMapper.countRefund(refundParam);
        // 统计提现待审核
        PayoutCountParam payoutParam = new PayoutCountParam();
        // 自营网点待审核
        AuditCountParam siteParam = new AuditCountParam();
        // 统计坏返待审核
        AuditCountParam repairParam = new AuditCountParam();
        // 统计报废待审核
        AuditCountParam discardParam = new AuditCountParam();
        // 统计盘点待审核
        AuditCountParam stockTakeParam = new AuditCountParam();
        // 统计待入库单
        StorageTicketCountParam storageTicketParam = new StorageTicketCountParam();
        // 统计待上传物流信息
        StorageTicketCountParam outStorageParam = new StorageTicketCountParam();
        if (!Objects.equals(RoleTypes.PLATE.getCode(), userType)) {
            payoutParam.setBelongId(belongId);
            siteParam.setBelongId(belongId);
            repairParam.setBelongId(belongId);
            discardParam.setBelongId(belongId);
            stockTakeParam.setBelongId(belongId);
        }
        storageTicketParam.setBelongId(belongId);
        outStorageParam.setBelongId(belongId);
        payoutParam.setApplyStatus(1);
        Integer payoutNums = simpleMapper.countPayout(payoutParam);

        siteParam.setAuditStatus(AuditStatus.WAIT.getCode());
        Integer siteNums = simpleMapper.countSiteAudit(siteParam);

        // 统计加盟待审核
        AllianceCountParam allianceParam = new AllianceCountParam();
        allianceParam.setAllianceStatus(AuditStatus.WAIT.getCode());
        Integer allianceNums = simpleMapper.countAlliance(allianceParam);

        repairParam.setAuditStatus(AuditStatus.WAIT.getCode());
        Integer repairNums = simpleMapper.countRepair(repairParam);

        discardParam.setAuditStatus(AuditStatus.WAIT.getCode());
        Integer discardNums = simpleMapper.countDiscard(discardParam);

        stockTakeParam.setAuditStatus(AuditStatus.WAIT.getCode());
        Integer stockTakeNums = simpleMapper.countStockTake(stockTakeParam);

        storageTicketParam.setStorageStatus(StorageStatus.WAIT_STORAGE.getCode());
        storageTicketParam.setStorageType(StorageType.INTO_STORAGE.getCode());
        Integer intoNums = simpleMapper.countStorageTicket(storageTicketParam);

        outStorageParam.setOperateStatus(StorageOperateSatus.NONE.getCode());
        outStorageParam.setStorageStatus(StorageStatus.ALREADY_STORAGE.getCode());
        outStorageParam.setStorageType(StorageType.OUT_STORAGE.getCode());
        Integer outNums = simpleMapper.countStorageTicket(outStorageParam);

        AwaitHandleVO awaitHandleData = new AwaitHandleVO();
        Map<Integer, Integer> map = new HashMap<>();
        if (Objects.equals(RoleTypes.PLATE.getCode(), userType)) {
            map.put(AuditTypes.REFUND.getCode(), refundNums);
            map.put(AuditTypes.ALLIANCE.getCode(), allianceNums);
        }
        map.put(AuditTypes.PAYOUT.getCode(), payoutNums);
        map.put(AuditTypes.SITE.getCode(), siteNums);
        map.put(AuditTypes.REPAIR.getCode(), repairNums);
        map.put(AuditTypes.DISCARD.getCode(), discardNums);
        map.put(AuditTypes.STOCK_TAKE.getCode(), stockTakeNums);
        awaitHandleData.setAuditMap(map);
        awaitHandleData.setIntoStorage(intoNums);
        awaitHandleData.setExpressStorage(outNums);
        return awaitHandleData;
    }

    /**
     * @Title productInfo
     * @Desc 商品概况
     * @Date 2024-09-06 15:02:22.791
     * @Return ProductInfoData
     */
    public ProductInfoVO productInfo() {
        LoginInfo user = SystemContext.getUser();
        String userType = user.getUserType();
        Long belongId = user.getBelongId();
        logs.info("【商品概况】当前登录用户类型:{},当前用户所属ID:{}", userType, belongId);

        // 统计全部商品
        Integer productNums = simpleMapper.countProduct(ProductAgentCountParam.builder().belongId(belongId).status(LogicCode.NO).build());

        // 可用库存
        BigDecimal usableStock = simpleMapper.allUsableStock(belongId);

        // 达到预警值的库存
        Integer lowStock = simpleMapper.warnStock(belongId);

        ProductInfoVO productInfoData = new ProductInfoVO();
        productInfoData.setProductNums(productNums);
        productInfoData.setUsableStock(usableStock);
        productInfoData.setLowStock(lowStock);
        return productInfoData;
    }


    /**
     * @param param 过滤信息
     * @Title salesStats
     * @Desc 销售统计
     * @Date 2024-09-12 15:00:59.004
     * @Return List<SaleTrend>
     */
    public List<SaleTrendVO> salesStats(StatisticsDataParam param) {
        param.setExport(true);
        LoginInfo user = SystemContext.getUser();
        String userType = user.getUserType();
        Long belongId = user.getBelongId();
        logs.info("【销售统计】当前登录用户类型:{},当前用户所属ID:{}", userType, belongId);
        if (Objects.equals(RoleTypes.AGENT.getCode(), userType)) {
            param.setParentId(belongId);
        }
        if (Objects.equals(RoleTypes.SITE.getCode(), userType)) {
            param.setBelongId(belongId);
        }

        Integer statsType = param.getStatsType();
        logs.info("【销售统计】统计类型:{}", statsType);
        Assert.isTrue(BeanUtils.isNotNull(statsType), ErrorEnum.CHECKED_911001.getText());

        StatisticsDataConvert.paramTime(param);

        LocalDate begin = DateUtils.parseLocalDate(param.getBeginDay());
        LocalDate close = DateUtils.parseLocalDate(param.getCloseDay());

        List<SaleTrendVO> trendList;
        List<SaleTrendVO> list;
        StatsDTO statsDTO = new StatsDTO();
        statsDTO.setBeginDay(begin);
        statsDTO.setCloseDay(close);
        if (Objects.equals(StatsType.DAY.getCode(), statsType)) {
            list = complexMapper.salesStatsByDay(param);
            statsDTO.setStatsType(StatsType.DAY.getCode());
            statsDTO.set(SALE_LIST, list);
            trendList = addSaleTrend(statsDTO);
        } else {
            list = complexMapper.salesStatsByMonth(param);
            statsDTO.setStatsType(StatsType.MONTH.getCode());
            statsDTO.set(SALE_LIST, list);
            trendList = addSaleTrend(statsDTO);
        }

        return trendList;
    }

    /**
     * @param param 过滤信息
     * @Title earnsStats
     * @Desc 收益统计
     * @Date 2024-09-12 15:27:41.328
     * @Return List<PlatformEarnData>
     */
    public List<PlatformEarnVO> earnsStats(StatisticsDataParam param) {
        param.setExport(true);
        LoginInfo user = SystemContext.getUser();
        String userType = user.getUserType();
        Long belongId = user.getBelongId();
        logs.info("【收益统计】当前登录用户类型:{},当前用户所属ID:{}", userType, belongId);
        if (Objects.equals(RoleTypes.PLATE.getCode(), userType)) {
            param.setTradeType(TradeTypes.AGENT_COSTING.getCode());
        }
        if (Objects.equals(RoleTypes.AGENT.getCode(), userType)) {
            param.setParentId(belongId);
            param.setTradeType(TradeTypes.PRODUCT_PROFIT.getCode());
        }
        if (Objects.equals(RoleTypes.SITE.getCode(), userType)) {
            param.setBelongId(belongId);
            param.setTradeType(TradeTypes.MANAGER_SHARING.getCode());
        }


        Integer statsType = param.getStatsType();
        logs.info("【收益统计】统计类型:{}", statsType);
        Assert.isTrue(BeanUtils.isNotNull(statsType), ErrorEnum.CHECKED_911001.getText());
        StatisticsDataConvert.paramTime(param);

        LocalDate begin = DateUtils.parseLocalDate(param.getBeginDay());
        LocalDate close = DateUtils.parseLocalDate(param.getCloseDay());


        List<EarnTrendVO> trendList;
        List<EarnTrendVO> list;

        StatsDTO dto = new StatsDTO();
        dto.setBeginDay(begin);
        dto.setCloseDay(close);
        if (Objects.equals(StatsType.DAY.getCode(), statsType)) {
            dto.setStatsType(StatsType.DAY.getCode());
            list = complexMapper.earnsStatsByDay(param);
            dto.set(EARN_LIST, list);
            trendList = addEarnTrend(dto);
        } else {
            dto.setStatsType(StatsType.MONTH.getCode());
            list = complexMapper.earnsStatsByMonth(param);
            dto.set(EARN_LIST, list);
            trendList = addEarnTrend(dto);
        }

        List<PlatformEarnVO> dateList = new ArrayList<>();

        // 处理收益比例
        for (EarnTrendVO trendData : trendList) {
            PlatformEarnVO data = new PlatformEarnVO();
            BeanUtils.clone(trendData, data);
            BigDecimal orderAmount = trendData.getOrderAmount();
            BigDecimal earnAmount = trendData.getEarnAmount();

            if (!DecimalUtils.compare(orderAmount, BigDecimal.ZERO) && !DecimalUtils.compare(earnAmount, BigDecimal.ZERO)) {
                BigDecimal ratio = trendData.getEarnAmount().divide(trendData.getOrderAmount(), RoundingMode.CEILING);
                data.setRatio(ratio);
            }
            dateList.add(data);
        }
        return dateList;
    }


    /**
     * @param param 过滤信息
     * @Title agentLinkageQuery
     * @Desc 代理联动查询
     * @Date 2024-09-11 10:47:16.842
     * @Return List<LinkageQueryVO>
     */
    public List<LinkageQueryVO> agentLinkageQuery(LinkageQueryParam param) {
        return simpleMapper.agentLinkageQuery(param);
    }

    /**
     * @param param 过滤信息
     * @Title siteLinkageQuery
     * @Desc 网点联动查询
     * @Date 2024-09-11 11:02:00.621
     * @Return List<LinkageQueryVO>
     */
    public List<LinkageQueryVO> siteLinkageQuery(LinkageQueryParam param) {
        handleLinkageQuery(param);
        return simpleMapper.siteLinkageQuery(param);
    }

    //------------------------------------------------小程序端-------------------------------------------------------

    /**
     * @param cabinetParam 货柜参数
     * @Title fillCargoContainerList
     * @Desc 分页查询货柜补货列表
     * @Date 2024-08-31 10:46:26.036
     * @Return List<FillCargoContainerVO> 货柜补货列表
     */
    public List<FillCargoContainerVO> fillCargoContainerList(FillCargoParam cabinetParam) {
        LoginInfo user = SystemContext.getUser();
        Assert.isTrue(BeanUtils.isNotNull(user), ErrorEnum.BUSINESS_121006.getText());
        Long belongId = user.getBelongId();
        logs.info("【货柜补货列表】所属ID:{}", belongId);
        cabinetParam.setBelongId(belongId);
        return getCargoContainerList(cabinetParam);
    }

    /**
     * @Title fillCargoContainerInfo
     * @Desc 货柜补货详情
     * @Date 2024-08-31 10:47:02.823
     * @Return FillCargoContainerVO
     */
    public FillCargoContainerVO fillCargoContainerInfo(FillCargoParam cabinetParam) {
        List<FillCargoContainerVO> list = getCargoContainerList(cabinetParam);
        return BeanUtils.isNotNull(list) ? list.get(0) : null;
    }

    /**
     * @param cabinetParam 货柜参数
     * @Title fillCargoProductList
     * @Desc 分页查询商品补货列表
     * @Date 2024-08-31 10:47:29.848
     * @Return List<FillCargoProductVO> 商品补货列表
     */
    public List<FillCargoProductVO> fillCargoProductList(FillCargoParam cabinetParam) {
        LoginInfo user = SystemContext.getUser();
        Assert.isTrue(BeanUtils.isNotNull(user), ErrorEnum.BUSINESS_121006.getText());
        Long belongId = user.getBelongId();
        logs.info("【商品补货列表】所属ID:{}", belongId);
        cabinetParam.setBelongId(belongId);
        return getCargoProductList(cabinetParam);
    }

    /**
     * @Title fillCargoProductInfo
     * @Desc 商品补货详情
     * @Date 2024-08-31 10:47:58.647
     * @Return List<FillCargoContainerVO> 商品补货详情
     */
    public List<FillCargoContainerVO> fillCargoProductInfo(FillCargoParam cabinetParam) {
        cabinetParam.setBelongId(SystemContext.getBelongId());
        return complexMapper.searchFillCargoList(cabinetParam);
    }

    /**
     * @Title fillCargoData
     * @Desc 补货数据
     * @Date 2024-08-31 10:48:21.832
     * @Return FillCargoDataVO 补货数据
     */
    public FillCargoDataVO fillCargoData() {
        LoginInfo user = SystemContext.getUser();
        Assert.isTrue(BeanUtils.isNotNull(user), ErrorEnum.BUSINESS_121006.getText());
        Long userId = user.getUserId();
        Long belongId = user.getBelongId();
        logs.info("【商品补货详情】当前用户ID:{}, 所属ID:{}", userId, belongId);

        StaffDO staff = AggregateCache.getStaff(userId);
        Assert.isTrue(BeanUtils.isNotNull(staff), ErrorEnum.BUSINESS_121006.getText());

        Integer cabinetNums = simpleMapper.countFillCargoContainerNums(belongId, null);
        logs.info("【补货数据】待补货货柜数量：{}", cabinetNums);

        Integer productNums = simpleMapper.countFillCargoProductNums(belongId, null);
        logs.info("【补货数据】待补货商品数量：{}", productNums);

        Integer todayFillCargoNums = simpleMapper.todayFillCargoNums(userId);
        logs.info("【补货数据】今日已补货次数：{}", todayFillCargoNums);

        Integer totalFillCargoNums = staff.getFillCargoCount();
        logs.info("【补货数据】总共捕获次数：{}", totalFillCargoNums);

        Integer threeCabinetNums = simpleMapper.countFillCargoContainerNums(belongId, LogicCode.NO);
        logs.info("【补货数据】超三天待补货货柜数量：{}", threeCabinetNums);

        Integer threeProductNums = simpleMapper.countFillCargoProductNums(belongId, LogicCode.NO);
        logs.info("【补货数据】超三天待补货商品数量：{}", threeProductNums);

        FillCargoDataVO vo = new FillCargoDataVO();
        vo.setProductNums(productNums);
        vo.setContainerNums(cabinetNums);
        vo.setTodayFillCargoNums(todayFillCargoNums);
        vo.setTotalFillCargoNums(totalFillCargoNums);
        vo.setThreeContainerNums(threeCabinetNums);
        vo.setThreeProductNums(threeProductNums);
        return vo;
    }

    /**
     * @param month 月份数
     * @Title fillCargoDataByMonth
     * @Desc 员工每月补货数据
     * @Date 2024-08-31 10:48:43.249
     * @Return Integer 补货数据
     */
    public Integer fillCargoDataByMonth(String month) {
        LoginInfo user = SystemContext.getUser();
        Assert.isTrue(BeanUtils.isNotNull(user), ErrorEnum.BUSINESS_121006.getText());
        Long userId = user.getUserId();
        Integer monthNums = simpleMapper.monthFillCargoNums(userId, month);
        logs.info("【每月补货数据】员工每月补货数据:{}", monthNums);
        return monthNums;
    }

    /**
     * @Title fillCargoDateByYear
     * @Desc 员工按年分月补货次数
     * @Date 2024-08-31 10:45:20.847
     * @Return List<FillCargoTimeDataVO>
     */
    public List<FillCargoTimeDataVO> fillCargoDateByYear() {
        LoginInfo user = SystemContext.getUser();
        Assert.isTrue(BeanUtils.isNotNull(user), ErrorEnum.BUSINESS_121006.getText());
        Long userId = user.getUserId();
        List<FillCargoTimeDataVO> dataList = simpleMapper.yearFillCargoNums(userId);
        return this.statisticsByYear(dataList);
    }

    //--------------------------------------------- 补参 -----------------------------------------------


    /**
     * @Title getYearFirstMonth
     * @Desc 获取当前月份第一天
     * @Date 2024-08-31 10:43:35.641
     * @Return List<FillCargoTimeDataVO>
     */
    public List<FillCargoTimeDataVO> getYearFirstMonth() {
        List<FillCargoTimeDataVO> list = new ArrayList<>();
        int currentYear = YearMonth.now().getYear();
        for (int month = 1; month <= 12; month++) {
            YearMonth yearMonth = YearMonth.of(currentYear, month);
            FillCargoTimeDataVO vo = new FillCargoTimeDataVO();
            vo.setDate(String.valueOf(yearMonth));
            vo.setNums(0);
            list.add(vo);
        }
        return list;
    }

    /**
     * @param list 过滤信息
     * @Title statisticsByYear
     * @Desc 获取商品今年数据
     * @Date 2024-08-31 10:42:10.363
     * @Return List<FillCargoTimeDataVO>
     */
    public List<FillCargoTimeDataVO> statisticsByYear(List<FillCargoTimeDataVO> list) {
        List<FillCargoTimeDataVO> dataVOList = this.getYearFirstMonth();
        for (FillCargoTimeDataVO vo : dataVOList) {
            for (FillCargoTimeDataVO productSalesDto : list) {
                if (vo.getDate().equals(productSalesDto.getDate())) {
                    vo.setNums(productSalesDto.getNums());
                }
            }
        }
        return dataVOList;
    }

    /**
     * --------------------------------------------- 历史统计 ---------------------------------------------
     */

    private StaffDO currentStaff() {
        LoginInfo user = SystemContext.getUser();
        Assert.isTrue(BeanUtils.isNotNull(user), "未找到当前登录用户信息");
        Long userId = user.getUserId();
        logs.info("【员工统计】用户ID:{}", userId);
        StaffDO staff = AggregateCache.getStaff(userId);
        Assert.isTrue(BeanUtils.isNotNull(staff), "未找到员工信息");
        return staff;
    }

    /**
     * @Title getStaffTransactionData
     * @Desc 获取员工交易数据统计
     * @Date 2024-06-04 13:58:04.337
     * @Return StaffTradeData 员工交易信息
     */
    public StaffTradeVO getStaffTransactionData() {
        StaffDO staff = currentStaff();
        StaffTradeVO staffData = new StaffTradeVO();
        StaffTradeAnalysisParam sp = StaffTradeAnalysisParam.builder().staffId(staff.getId()).build();
        // 获取货柜的总交易笔数
        int count = simpleMapper.selectTotalCount(sp);
        logs.info("货柜总共交易笔数【{}】", count);

        // 获取货柜的总交易额
        BigDecimal totalPrice = simpleMapper.selectTotalPrice(sp);
        logs.info("货柜总交易额【{}】", totalPrice);

        // 获取本周交易金额
        BigDecimal weekPrice = simpleMapper.selectWeekPrice(sp);
        logs.info("本周交易金额【{}】", weekPrice);

        // 获取上周交易金额
        BigDecimal lastWeekPrice = simpleMapper.selectLastWeekPrice(sp);
        logs.info("上周交易金额【{}】", lastWeekPrice);

        // 获取本月交易金额
        BigDecimal monthPrice = simpleMapper.selectMonthPrice(sp);
        logs.info("本月交易金额【{}】", monthPrice);

        // 获取上月交易金额
        BigDecimal lastMonthPrice = simpleMapper.selectLastMonthPrice(sp);
        logs.info("上月交易金额【{}】", lastMonthPrice);

        staffData.setTotalCount(count);
        staffData.setTotalPrice(totalPrice);
        staffData.setWeekPrice(weekPrice);
        staffData.setMonthPrice(monthPrice);
        staffData.setCompareWeekPrice(calculateGrowthRate(lastWeekPrice, weekPrice));
        staffData.setCompareMonthPrice(calculateGrowthRate(lastMonthPrice, monthPrice));

        return staffData;
    }

    /**
     * @Title getStaffContainerData
     * @Desc 获取员工货柜数据统计
     * @Date 2024-06-04 14:47:22.124
     * @Return StaffContainerData
     */
    public StaffContainerVO getStaffContainerData() {
        StaffContainerVO staffData = new StaffContainerVO();
        StaffDO staff = currentStaff();
        //获取货柜总数量
        Long siteId = staff.getManagerId();
        logs.info("【员工统计】网点ID:{}", siteId);
        List<Pair<Integer, Integer>> cabinetList = simpleMapper.getCabinetBySiteId(siteId);

        //获取货柜总数 货柜激活数 货柜未激活数
        countCabinet(staffData, cabinetList);
        StaffTradeAnalysisParam.StaffTradeAnalysisParamBuilder build
                = StaffTradeAnalysisParam.builder().staffId(staff.getId());
        // 获取货柜七天交易数
        Integer sevenCount = simpleMapper.selectCountByDay(build.day(6).build());
        logs.info("货柜七天交易数【{}】", sevenCount);

        // 获取货柜十五天交易数
        Integer fifteenCount = simpleMapper.selectCountByDay(build.day(14).build());
        logs.info("货柜十五天交易数【{}】", sevenCount);

        // 获取货柜三十天交易数
        Integer thirtyCount = simpleMapper.selectCountByDay(build.day(29).build());
        logs.info("货柜三十天交易数【{}】", sevenCount);

        // 获取货柜六十天交易数
        Integer sixtyCount = simpleMapper.selectCountByDay(build.day(59).build());
        logs.info("货柜六十天交易数【{}】", sevenCount);

        // 获取货柜一百八十天交易数
        Integer oneEightCount = simpleMapper.selectCountByDay(build.day(179).build());
        logs.info("货柜一百八十天交易数【{}】", sevenCount);

        staffData.setSevenCount(sevenCount);
        staffData.setFifteenCount(fifteenCount);
        staffData.setThirtyCount(thirtyCount);
        staffData.setSixtyCount(sixtyCount);
        staffData.setOneEightCount(oneEightCount);

        return staffData;
    }


    /**
     * @param month 月份
     * @Title getStaffTransactionDataMonth
     * @Desc 获得月度交易数据
     * @Date 2024-06-04 14:47:37.413
     * @Return StaffTradeDataDetail
     */
    public StaffTradeDetailVO getStaffTransactionDataMonth(String month) {
        LoginInfo user = SystemContext.getUser();
        Assert.isTrue(BeanUtils.isNotNull(user), ErrorEnum.BUSINESS_121006.getText());
        Long userId = user.getUserId();
        logs.info("【交易数据】当前用户ID:{}", userId);
        StaffDO staff = AggregateCache.getStaff(userId);
        StaffTradeDetailVO staffData = new StaffTradeDetailVO();

        StaffTradeAnalysisParam p = StaffTradeAnalysisParam.builder().staffId(staff.getId()).month(month).build();

        // 获取月度交易总额
        BigDecimal totalPrice = simpleMapper.selectMonthPriceByMonth(p);
        logs.info("月度交易总额【{}】", totalPrice);

        // 获取月度交易笔数
        Integer totalCount = simpleMapper.selectMonthCountPriceByMonth(p);
        logs.info("月度交易笔数【{}】", totalCount);

        // 获取月度商品交易数据排行
        List<ProductAmtSumVO> productList = simpleMapper.selectMonthProductByMonth(p);
        logs.info("月度商品销售排行【{}】", productList);

        // 获取该月每日的交易数额
        List<StaffTradeEveryDayVO> dayList = simpleMapper.selectDayTradeByMonth(p);
        logs.info("该月每日交易数额【{}】", dayList);

        //获取当前月份第一天

        LocalDate startDate = getMonthFirstDay(month);

        YearMonth yearMonth = YearMonth.parse(month.substring(0, 7));
        LocalDate endDate = yearMonth.atEndOfMonth();

        // 创建每日统计结果的Map，并初始化为0
        Map<LocalDate, BigDecimal> dailyStatistics = new TreeMap<>();
        for (LocalDate date = startDate; !date.isAfter(endDate); date = date.plusDays(1)) {
            dailyStatistics.put(date, BigDecimal.ZERO);
        }
        // 根据查询结果更新每日统计数据
        for (StaffTradeEveryDayVO staffTradeEveryDay : dayList) {
            dailyStatistics.put(LocalDate.parse(staffTradeEveryDay.getDayTime()), staffTradeEveryDay.getAmount());
        }
        Object[] objects = dailyStatistics.entrySet().toArray();

        staffData.setTotalCount(totalCount);
        staffData.setTotalPrice(totalPrice);
        staffData.setProductRanking(productList);
        staffData.setDetails(objects);

        return staffData;
    }

    /**
     * @Title getStaffContainerDataDetail
     * @Desc 获取货柜近几天交易额
     * @Date 2024-06-04 14:48:12.156
     * @Return Map<String, List < StaffTradeEveryDay>>
     */
    public Map<String, List<StaffTradeEveryDayVO>> getStaffContainerDataDetail() {
        LoginInfo user = SystemContext.getUser();
        Assert.isTrue(BeanUtils.isNotNull(user), "未找到当前登录用户信息");
        Long userId = user.getUserId();
        logs.info("【员工交易】用户ID:{}", userId);
        StaffDO staff = AggregateCache.getStaff(userId);
        Assert.isTrue(BeanUtils.isNotNull(staff), "未找到员工信息");
        //获取货柜ID集合
        List<Long> ids = getContainerIdsByStaffId(userId);
        //获取近7天交易数据
        List<StaffTradeEveryDayVO> sevenDay = new ArrayList<>();
        List<StaffTradeEveryDayVO> fifteenDay = new ArrayList<>();
        if (BeanUtils.isNotNull(ids)) {
            sevenDay = simpleMapper.selectContainerDataDetailByDay(StaffTradeAnalysisParam.builder().staffId(staff.getId()).day(7).build());
            // 获取近15天交易数据
            fifteenDay = simpleMapper.selectContainerDataDetailByDay(StaffTradeAnalysisParam.builder().staffId(staff.getId()).day(15).build());
        }
        //获取返回数据
        Map<String, List<StaffTradeEveryDayVO>> map = new TreeMap<>();

        map.put("seven", addDayData(sevenDay, 6));
        map.put("fifteen", addDayData(fifteenDay, 14));


        return map;
    }

    //-------------------------------------------方法/补参------------------------------------------------*/

    /**
     * @param param 过滤信息
     * @Title handleLinkageQuery
     * @Desc 处理特殊查询参数
     * @Date 2024-09-11 11:43:22.086
     */
    public void handleLinkageQuery(LinkageQueryParam param) {
        AggregateParamConvert.handleLinkageQuery(param);
    }

    /**
     * @param trendType 时间类型
     * @Title handleTime
     * @Desc 处理时间
     * @Date 2024-09-04 11:16:43.730
     * @Return Map<String, LocalDate>
     */
    public Map<String, LocalDate> handleTime(Integer trendType) {
        Map<String, LocalDate> timeMap = new HashMap<>();

        LocalDate beginDay = LocalDate.now();
        LocalDate closeDay = LocalDate.now();

        if (Objects.equals(TrendType.RECENT_SEVEN.getCode(), trendType)) {
            // 近七天
            beginDay = closeDay.plusDays(-6);
        } else if (Objects.equals(TrendType.THIS_MONTH.getCode(), trendType)) {
            // 本月
            beginDay = beginDay.with(TemporalAdjusters.firstDayOfMonth());
        } else if (Objects.equals(TrendType.LAST_MONTH.getCode(), trendType)) {
            // 上月
            beginDay = beginDay.minusMonths(1).with(TemporalAdjusters.firstDayOfMonth());
            closeDay = closeDay.minusMonths(1).with(TemporalAdjusters.lastDayOfMonth());
        } else {
            //近半年
            beginDay = beginDay.minusMonths(5).with(TemporalAdjusters.firstDayOfMonth());
        }

        timeMap.put(BEGIN_DAY, beginDay);
        timeMap.put(CLOSE_DAY, closeDay);

        return timeMap;
    }

    /**
     * @param dto 过滤信息
     * @Title addEarnTrend
     * @Desc 补充收益走势数据
     * @Date 2024-09-21 11:36:08.706
     * @Return List<EarnTrendData>
     */
    public List<EarnTrendVO> addEarnTrend(StatsDTO dto) {
        LocalDate beginDay = dto.getBeginDay();
        LocalDate closeDay = dto.getCloseDay();
        Integer statsType = dto.getStatsType();
        List<EarnTrendVO> list = dto.get(EARN_LIST);

        List<EarnTrendVO> trendList = new ArrayList<>();
        if (Objects.equals(StatsType.DAY.getCode(), statsType)) {
            for (LocalDate date = beginDay; !date.isAfter(closeDay); date = date.plusDays(1)) {
                EarnTrendVO trend = new EarnTrendVO();
                trend.setDate(date.format(DateTimeFormatter.ofPattern("MM-dd")));
                trendList.add(trend);
            }
        }
        if (Objects.equals(StatsType.MONTH.getCode(), statsType)) {
            for (LocalDate date = beginDay; !date.isAfter(closeDay); date = date.plusMonths(1)) {
                EarnTrendVO trend = new EarnTrendVO();
                trend.setDate(date.format(DateTimeFormatter.ofPattern("yyyy-MM")));
                trendList.add(trend);
            }
        }

        Map<String, EarnTrendVO> map = new HashMap<>();
        for (EarnTrendVO earnTrendData : list) {
            map.put(earnTrendData.getDate(), earnTrendData);
        }

        for (EarnTrendVO earnTrendData : trendList) {
            if (map.containsKey(earnTrendData.getDate())) {
                EarnTrendVO data = map.get(earnTrendData.getDate());
                BeanUtils.clone(data, earnTrendData);
            }
        }
        return trendList;
    }

    /**
     * @param dto 过滤信息
     * @Title addSaleTrend
     * @Desc 补充销售走势数据
     * @Date 2024-09-21 11:36:42.739
     * @Return List<SaleTrend>
     */
    public List<SaleTrendVO> addSaleTrend(StatsDTO dto) {
        List<SaleTrendVO> list = dto.get(SALE_LIST);
        LocalDate beginDate = dto.getBeginDay();
        LocalDate closeDate = dto.getCloseDay();
        Integer statsType = dto.getStatsType();

        List<SaleTrendVO> trendList = new ArrayList<>();
        if (Objects.equals(StatsType.MONTH.getCode(), statsType)) {
            for (LocalDate date = beginDate; !date.isAfter(closeDate); date = date.plusMonths(1)) {
                SaleTrendVO trend = new SaleTrendVO();
                trend.setDate(date.format(DateTimeFormatter.ofPattern("yyyy-MM")));
                trend.setCostPrice(BigDecimal.ZERO);
                trend.setGrossPrice(BigDecimal.ZERO);
                trend.setOrderAmount(BigDecimal.ZERO);
                trend.setOrderNums(0);
                trendList.add(trend);
            }
        }

        if (Objects.equals(StatsType.DAY.getCode(), statsType)) {
            for (LocalDate date = beginDate; !date.isAfter(closeDate); date = date.plusDays(1)) {
                SaleTrendVO trend = new SaleTrendVO();
                trend.setDate(date.format(DateTimeFormatter.ofPattern("MM-dd")));
                trend.setCostPrice(BigDecimal.ZERO);
                trend.setGrossPrice(BigDecimal.ZERO);
                trend.setOrderAmount(BigDecimal.ZERO);
                trend.setOrderNums(0);
                trendList.add(trend);
            }
        }

        Map<String, SaleTrendVO> map = new HashMap<>();
        for (SaleTrendVO saleTrend : list) {
            map.put(saleTrend.getDate(), saleTrend);
        }

        // 根据查询结果更新每日统计数据
        for (SaleTrendVO saleTrend : trendList) {
            if (map.containsKey(saleTrend.getDate())) {
                SaleTrendVO trend = map.get(saleTrend.getDate());
                BeanUtils.clone(trend, saleTrend);
                // 管理员才需要计算毛利
                if (BeanUtils.isNotNull(trend.getCostPrice())) {
                    BigDecimal grossPrice = trend.getOrderAmount().subtract(trend.getCostPrice());
                    saleTrend.setGrossPrice(grossPrice);
                }
            }
        }
        return trendList;
    }

    public List<StaffTradeEveryDayVO> addDayData(List<StaffTradeEveryDayVO> list, Integer day) {
        //获取今天日期
        LocalDate today = LocalDate.now();
        //获取前几天日期
        LocalDate beforeDay = today.plusDays(-day);

        List<StaffTradeEveryDayVO> dailyStatistics = new ArrayList<>();
        for (LocalDate date = beforeDay; !date.isAfter(today); date = date.plusDays(1)) {
            StaffTradeEveryDayVO tradeEveryDay = new StaffTradeEveryDayVO();
            tradeEveryDay.setDayTime(date.format(DateTimeFormatter.ofPattern("yyyy-MM-dd")));
            tradeEveryDay.setQuantity(0);
            dailyStatistics.add(tradeEveryDay);
        }

        // 根据查询结果更新每日统计数据
        for (StaffTradeEveryDayVO dailyStatistic : dailyStatistics) {
            for (StaffTradeEveryDayVO staffTradeEveryDay : list) {
                if (dailyStatistic.getDayTime().equals(staffTradeEveryDay.getDayTime())) {
                    dailyStatistic.setQuantity(staffTradeEveryDay.getQuantity());
                }
            }
        }
        return dailyStatistics;
    }

    /**
     * @param month 月份
     * @Title getMonthFirstDay
     * @Desc 获取月份第一天
     * @Date 2024-06-04 14:48:30.712
     * @Return LocalDate
     */
    public LocalDate getMonthFirstDay(String month) {
        String time = month.substring(0, 7) + "-01";
        return LocalDate.parse(time, DateTimeFormatter.ofPattern(TimeUtils.YYYY_MM_DD));
    }

    /**
     * @Title getContainerIds
     * @Desc 获取员工的货柜ID
     * @Date 2024-06-04 14:49:05.574
     * @Return List<Long>
     */
    public List<Long> getContainerIdsByStaffId(Long staffId) {
        return simpleMapper.getContainerByStaffId(staffId);
    }

    /**
     * @param data        员工货柜数据
     * @param cabinetList 货柜信息
     * @Title getContainerCount
     * @Desc 获取货柜总数 激活数 未激活数
     * @Date 2024-06-04 14:49:20.370
     */
    public void countCabinet(StaffContainerVO data, List<Pair<Integer, Integer>> cabinetList) {
        Integer totalCount = cabinetList.size();
        Integer useCount = 0;
        Integer unUseCount = 0;
        // 将激活与未激活分开
        for (Pair<Integer, Integer> cabinet : cabinetList) {
            if (cabinet.getKey().equals(OnlineStatus.ONLINE.getCode())) {
                useCount++;
            } else if (cabinet.getValue().equals(OnlineStatus.OFFLINE.getCode())) {
                unUseCount++;
            }
        }

        logs.info("货柜总数:{},在线货柜数:{},离线货柜数:{} ", totalCount, useCount, unUseCount);
        data.setTotalCount(totalCount);
        data.setUsingCount(useCount);
        data.setUnUsingCount(unUseCount);
    }

    /**
     * @param original 原始值
     * @param later    比较值
     * @Title calculateGrowthRate
     * @Desc 计算两个数值百分比 前者被对比
     * @Date 2024-06-04 14:49:45.716
     * @Return String
     */
    public String calculateGrowthRate(BigDecimal original, BigDecimal later) {
        // 如果对比一样
        if (original.compareTo(later) == 0) {
            return "无变化";
        }
        BigDecimal fullRatio = BigDecimal.valueOf(100);
        int digitScale = 2;
        if (original.compareTo(later) < 0) {
            // 防止出现0的问题
            if (!DecimalUtils.compare(original)) {
                // 将大的减去小的再除以小的乘以百分比
                BigDecimal up = later.subtract(original).divide(original, digitScale, RoundingMode.CEILING).multiply(fullRatio);
                return "+" + up + "%";
            } else {
                return "+" + later.divide(BigDecimal.ONE, digitScale, RoundingMode.CEILING) + "%";
            }
        } else {
            if (!DecimalUtils.compare(later)) {
                BigDecimal down = original.subtract(later).divide(later, digitScale, RoundingMode.CEILING).multiply(fullRatio);
                return "-" + down + "%";
            } else {
                return "-" + original.divide(BigDecimal.ONE, digitScale, RoundingMode.CEILING) + "%";
            }
        }
    }

    public List<ScanStatisticsVO> scanStatisticsPage(ScanStatisticsParam param) {
        return simpleMapper.scanStatisticsPage(param);
    }

    public List<ScanStatisticsGroupVO> scanStatisticsGroup(ScanStatisticsParam param) {
        return simpleMapper.scanStatisticsGroup(param);
    }

    public List<ScanContainerVO> scanContainerPage(ScanStatisticsParam param) {
        return simpleMapper.scanContainerPage(param);
    }

    public List<ScanProductVO> scanProductPage(ScanProductParam param) {
        List<ScanProductVO> scanProductVOS = simpleMapper.scanProductPage(param);
        for (ScanProductVO scanProductVO : scanProductVOS) {
            scanProductVO.setProductTypeName(AggregateCache.getProductTypeName(scanProductVO.getProductType()));
        }
        return scanProductVOS;
    }
}