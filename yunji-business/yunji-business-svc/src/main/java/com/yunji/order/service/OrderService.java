package com.yunji.order.service;

import com.yunji.base.context.BaseCache;
import com.yunji.order.bo.*;
import com.yunji.order.dao.IOrderDao;
import com.yunji.order.domain.OrderDO;
import com.yunji.order.dto.OrderPageDTO;
import com.yunji.order.dto.OrderParam;
import com.yunji.product.cache.ProductCache;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Arrays;
import java.util.List;

/**
 * @Project: yunji-cabinet-mall
 * @Package: com.yunji.order.service.impl
 * @Title: OrderServiceImpl
 * @Description: 交易订单接口实现
 * <p>
 * History:
 * Date                     Version     Author          Summary
 * ============================================================
 * 2024-04-10 14:10:15      V1.0        XiaoZhang       新建类
 */
@Service
public class OrderService {
    protected final Logger logs = LoggerFactory.getLogger(this.getClass());

    @Resource
    private IOrderDao orderDao;

    public List<OrderDO> orderListByMember(ListOrderMemberBO memberBO) {
        return orderDao.orderListByMember(memberBO);
    }

    public List<OrderDO> orderScopeList(OrderPageDTO param) {
        return orderDao.orderPage(param);
    }

    public OrderDO getOrderById(Long id) {
        OrderDO byId = orderDao.getById(id);
        byId.setProductTypeName(ProductCache.getProductTypeName(byId.getProductType()));
        return byId;
    }

    public OrderDO getOrderByCode(String orderCode) {
        return orderDao.getOrderByCode(orderCode);
    }


    public Long getOrderIdByQrcode(GetOrderQrcodeBO bo) {
        return orderDao.getOrderIdByQrcode(bo);
    }

    public boolean existsQrcodeOrder(GetOrderQrcodeBO bo) {
        return orderDao.existsQrcodeOrder(bo);
    }

    public List<OrderDO> listDeliveryOrder(ListDeliveryOrderBO bo) {
        return orderDao.listDeliveryOrder(bo);
    }

    public List<OrderDO> ListScaleOrder(ListScaleOrderBO bo) {
        return orderDao.ListScaleOrder(bo);
    }

    public boolean createOrder(OrderDO order) {
        return orderDao.save(order);
    }

    public boolean updateOrder(OrderDO order) {
        return orderDao.updateById(order);
    }


    public boolean updateOrderStatus(OrderModifyStatusBO orderStatus) {
        return orderDao.updateOrderStatus(orderStatus);
    }

    public boolean deleteOrders(Long... ids) {
        return orderDao.removeByIds(Arrays.asList(ids));
    }

    public List<OrderDO> searchOrderStatus(Integer... status) {
        return orderDao.searchOrderStatus(Arrays.asList(status));
    }

    public List<String> searchTableFiled(OrderParam param) {
        return orderDao.searchTableFiled(param);
    }

    public boolean existsOrder(ExistsOrderBO existsOrderBO) {
        return orderDao.existsOrder(existsOrderBO);
    }

    public boolean existsBySiteIds(List<Long> siteIds) {
        return orderDao.existsBySiteIds(siteIds);
    }
}
