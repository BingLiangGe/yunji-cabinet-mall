package com.yunji.order.business.delay;

import com.yunji.order.bo.OrderScaleBO;
import com.yunji.order.business.OrderBusiness;
import com.yunji.order.convert.OrderConvert;
import com.yunji.order.domain.OrderDO;
import com.yunji.order.emuns.Settlement;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.Objects;

/**
 * @Project: yunji-cabinet-mall
 * @Package: com.yunji.order.business.pattern
 * @Title: OrderScaleHandler
 * @Description: 订单分润
 * <p>
 * History:
 * Date						Version			Author			Summary
 * ========================================================================
 * 2024-04-20 16:43:35		V1.0			XiaoZhang		新建类
 */
@Component
public class OrderScaleHandler implements BusinessHandler {
    private static final Logger logs = LoggerFactory.getLogger(OrderScaleHandler.class);

    @Resource
    private OrderBusiness business;

    @Override
    public void process(OrderDO order) {
        logs.info("【延时订单分润】订单信息:{}", order);
        Long orderId = order.getOrderId();
        try {
            OrderDO info = business.getOrderById(orderId);
            OrderScaleBO orderScaleBO = OrderConvert.buildOrderScaleBO(info);
            if (Objects.equals(orderScaleBO.getSettlement(), Settlement.COMPLETED.getCode())) {
                logs.info("【延时订单分润】订单{}已清算", orderId);
                return;
            }
            business.settlements(orderScaleBO);
            logs.info("【延时订单分润】订单{}清算成功", orderId);
        } catch (Exception e) {
            logs.error("【延时订单分润】处理失败{}", orderId, e);
        }
    }
}