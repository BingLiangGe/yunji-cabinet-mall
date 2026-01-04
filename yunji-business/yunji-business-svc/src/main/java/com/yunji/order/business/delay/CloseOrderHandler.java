package com.yunji.order.business.delay;

import com.yunji.order.business.OrderBusiness;
import com.yunji.order.domain.OrderDO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;


/**
 * @Project: yunji-cabinet-mall
 * @Package: com.yunji.order.business.pattern
 * @Title: CloseOrder
 * @Description: 关闭订单
 * <p>
 * History:
 * Date						Version			Author			Summary
 * ========================================================================
 * 2024-04-20 16:41:16		V1.0			XiaoZhang		新建类
 */
@Component
public class CloseOrderHandler implements BusinessHandler {
    private static final Logger logs = LoggerFactory.getLogger(CloseOrderHandler.class);

    @Resource
    private OrderBusiness business;

    @Override
    @Transactional
    public void process(OrderDO order) {
        logs.info("【延时关闭订单】订单信息:{}", order);
        Long orderId = order.getOrderId();
        try {
            logs.info("【延时关闭订单】订单信息:{}", order);
            long createTime = order.getCreateTime().getTime();
            long currentTime = System.currentTimeMillis();
            logs.info("【延时关闭订单】当前时间：{},创建时间:{}", currentTime, createTime);
            business.closedOrder(order);
            logs.info("【延时关闭订单】订单{}关闭成功", orderId);
        } catch (Exception e) {
            logs.error("【延时关闭订单】订单关闭失败{}", orderId, e);
        }
    }
}