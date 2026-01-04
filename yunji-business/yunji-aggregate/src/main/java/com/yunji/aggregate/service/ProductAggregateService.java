package com.yunji.aggregate.service;

import com.yunji.aggregate.convert.AggregateParamConvert;
import com.yunji.aggregate.mapper.IProductAggregateMapper;
import com.yunji.aggregate.model.dto.analysis.LinkageQueryParam;
import com.yunji.aggregate.model.dto.analysis.ProductOrderStatisticsParam;
import com.yunji.aggregate.model.dto.order.StatsOrdersParams;
import com.yunji.aggregate.model.dto.product.PricingParam;
import com.yunji.aggregate.model.dto.product.ProductDTO;
import com.yunji.aggregate.model.dto.stock.StatisticsDataParam;
import com.yunji.aggregate.model.vo.analysis.LinkageQueryVO;
import com.yunji.aggregate.model.vo.order.StatsOrdersVO;
import com.yunji.aggregate.model.vo.product.PricingProductStatisticsVO;
import com.yunji.aggregate.model.vo.product.ProductOrderStatisticsVO;
import com.yunji.aggregate.model.vo.product.ProductStatisticsVO;
import com.yunji.common.constant.LogicCode;
import com.yunji.common.enums.common.RoleTypes;
import com.yunji.common.model.dto.LoginInfo;
import com.yunji.common.utils.bean.BeanUtils;
import com.yunji.system.context.SystemContext;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.util.Assert;

import javax.annotation.Resource;
import java.util.*;
import java.util.stream.Collectors;

@Service
@Slf4j
public class ProductAggregateService {

    @Resource
    private IProductAggregateMapper aggregateMapper;

    public List<ProductStatisticsVO> searchProductList(ProductDTO dto) {
        LoginInfo user = SystemContext.getUser();
        Long belongId = user.getBelongId();
        dto.setBelongId(belongId);
        dto.setAccreditStatus(LogicCode.NO);
        String userType = user.getUserType();
        if (RoleTypes.AGENT.getCode().equals(userType)) {
            dto.setBParentId(belongId);
        }
        if (RoleTypes.SITE.getCode().equals(userType)) {
            dto.setBBelongId(belongId);
        }
        return aggregateMapper.searchProductList(dto);
    }

    public List<PricingProductStatisticsVO> searchAgentPrice(PricingParam param) {
        LoginInfo user = SystemContext.getUser();
        Long belongId = user.getBelongId();
        String userType = user.getUserType();
        StatsOrdersParams statsParams = new StatsOrdersParams();
        if (RoleTypes.AGENT.getCode().equals(userType)) {
            param.setParentId(belongId);
        }

        if (RoleTypes.SITE.getCode().equals(userType)) {
            param.setBelongId(belongId);
        }
        BeanUtils.clone(param, statsParams);
        return aggregateMapper.searchPricingList(param);
    }

    public List<String> searchAgentName(String agentName) {
        Assert.isTrue((agentName.length() <= 15), "输入的代理商名称不合规");
        List<String> list = aggregateMapper.searchBarAgentName(agentName);
        return BeanUtils.isNotNull(list) ? list : Collections.emptyList();
    }

    public List<String> searchManagerName(String managerName) {
        Assert.isTrue((managerName.length() <= 15), "输入的代理商名称不合规");
        LoginInfo user = SystemContext.getUser();

        Long belongId = user.getBelongId();
        String userType = user.getUserType();

        PricingParam param = new PricingParam();
        param.setManagerName(managerName);
        if (BeanUtils.equals(RoleTypes.AGENT.getCode(), userType)) {
            param.setBelongId(belongId);
        }
        List<String> list = aggregateMapper.searchBarManagerName(param);
        return BeanUtils.isNotNull(list) ? list : Collections.emptyList();
    }

    public List<ProductOrderStatisticsVO> productSalesStats(ProductOrderStatisticsParam param) {
        return aggregateMapper.productSalesStats(param);
//        LoginInfo user = SystemContext.getUser();
//        Long belongId = user.getBelongId();
//        String userType = user.getUserType();
//        param.setBelongId(belongId);
//        param.setUserType(userType);
//        if (Objects.equals(RoleTypes.AGENT.getCode(), userType)) {
//            param.setParentId(belongId);
//        }
//
//        StatisticsDataConvert.paramTime(param);
//        List<ProductSalesVO> list = aggregateMapper.productSalesStats(param);
//
//        // 处理平均单价 售后率 毛利 毛利率
//        if (BeanUtils.isNull(list)) {
//            return new ArrayList<>();
//        }
//
//        for (ProductSalesVO vo : list) {
//            String productName = vo.getProductName();
//            BigDecimal orderNums = vo.getOrderNums();
//            BigDecimal allNums = vo.getAllNums();
//            BigDecimal orderAmount = vo.getOrderAmount();
//            BigDecimal totalCost = vo.getTotalCost();
//
//            BigDecimal averagePrice = BigDecimal.ZERO;
//            BigDecimal refundRate = BigDecimal.ZERO;
//            BigDecimal grossPrice = BigDecimal.ZERO;
//            BigDecimal grossRate = BigDecimal.ZERO;
//
//            log.info("【商品销售】{}商品——销售订单(已完成):{},总销售订单(已完成,已退款):{},销售金额:{},总成本:{}", productName, orderNums, allNums, orderAmount, totalCost);
//            // 处理平均单价
//            if (!DecimalUtils.compare(BigDecimal.ZERO, orderAmount) && !DecimalUtils.compare(BigDecimal.ZERO, allNums)) {
//                averagePrice = orderAmount.divide(allNums, 2, RoundingMode.DOWN);
//            }
//            // 处理售后率
//            if (!DecimalUtils.compare(orderNums, allNums) && DecimalUtils.more(allNums, orderNums)) {
//                refundRate = (allNums.subtract(orderNums)).divide(allNums, 4, RoundingMode.DOWN).multiply(new BigDecimal("100"));
//            }
//
//            // 处理毛利 毛利率
//            if (!DecimalUtils.compare(BigDecimal.ZERO, orderAmount) && !DecimalUtils.compare(BigDecimal.ZERO, totalCost)) {
//                grossPrice = orderAmount.subtract(totalCost);
//                grossRate = grossPrice.divide(orderAmount, 4, RoundingMode.DOWN).multiply(new BigDecimal("100"));
//            }
//
//            vo.setAveragePrice(averagePrice);
//            vo.setRefundRate(refundRate);
//            vo.setGrossPrice(grossPrice);
//            vo.setGrossRate(grossRate);
//        }
    }

    public List<LinkageQueryVO> productLinkageQuery(LinkageQueryParam param) {
        AggregateParamConvert.handleLinkageQuery(param);
        return aggregateMapper.productLinkageQuery(param);
    }

    public List<ProductStatisticsVO> agentSearch(ProductDTO dto) {
        dto.setUserType(RoleTypes.AGENT.getCode());
        dto.setAccreditStatus(LogicCode.NO);
        List<ProductStatisticsVO> list = aggregateMapper.searchProductList(dto);
        StatsOrdersParams params = AggregateParamConvert.currentUser();
        BeanUtils.clone(dto, params);
        List<StatsOrdersVO> statsList = aggregateMapper.statsOfOrdersByProduct(params);
        Map<Long, Integer> map = statsList.stream().collect(Collectors.toMap(StatsOrdersVO::getProductId, StatsOrdersVO::getNums, (k1, k2) -> k1));
        list.forEach(p -> {
            Long productId = p.getId();
            Integer nums = map.getOrDefault(productId, 0);
            p.setSale(Long.valueOf(nums));
        });
        return list;
    }
}
