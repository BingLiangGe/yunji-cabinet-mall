package com.yunji.app.order;

import com.yunji.common.base.BaseController;
import com.yunji.common.base.response.Response;
import com.yunji.common.base.response.ResponseHelper;
import com.yunji.common.event.EventConstant;
import com.yunji.common.event.RedissonEventBus;
import com.yunji.common.event.entity.RedissonEvent;
import com.yunji.order.bo.ListOrderMemberBO;
import com.yunji.order.business.OrderBusiness;
import com.yunji.order.convert.OrderConvert;
import com.yunji.order.domain.OrderDO;
import com.yunji.order.dto.OrderPageDTO;
import com.yunji.order.vo.OrderVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

/**
 * @Package com.yunji.app.order
 * FileName:	GateWayOrderController.java
 * Copyright:	Copyright © 2024 云集互联 All Rights Reserved
 * Company:		云集互联
 * @version: 1.0
 * @since: JDK 1.8.0_202
 * Create at:   2024-04-08 16:05:17
 * Description:
 * 移动端-订单模块
 * Modification History:
 * Author					Date						Version			Description
 * --------------------------------------------------------------------------------
 * XiaoZhang				2024-04-08 16:05:17			1.0				1.0 Version
 */
@RestController
@Api(tags = "移动端-订单模块")
@RequestMapping("/gateway/order")
public class GateWayOrderController extends BaseController {
    @Resource
    private OrderBusiness orderBusiness;

    @ApiOperation("同步历史订单")
    @GetMapping("/syncHistoryOrder")
    public Response<?> syncHistoryOrder(OrderPageDTO pageDTO) {
        pageDTO.setExport(true);
        List<OrderDO> orderDOS = orderBusiness.orderScopeList(pageDTO);
        for (OrderDO orderDO : orderDOS) {
            RedissonEventBus.getInstance().publishAsync(new RedissonEvent<>(EventConstant.ORDER_VISUAL_QUEUE_KEY,
                    OrderConvert.convertQueueDTO(orderDO)));
        }
        return ResponseHelper.success();
    }

    @ApiOperation("获取订单列表")
    @GetMapping("/listByPage")
    public Response<List<OrderDO>> list(ListOrderMemberBO order) {
        List<OrderDO> list = orderBusiness.searchMemberOrder(order);
        return ResponseHelper.successWithPage(list);
    }

    @ApiOperation("获取订单详细信息")
    @GetMapping(value = "/queryById")
    public Response<OrderDO> getInfo(@RequestParam("id") Long id) {
        OrderDO order = orderBusiness.selectOrder(id);
        return ResponseHelper.success(order);
    }

    @ApiOperation("新增订单")
    @PostMapping(value = "/addOrder")
    public Response<Long> add(@RequestBody OrderVO vo) {
        return ResponseHelper.success(orderBusiness.createOrder(vo));
    }

    @ApiOperation("完成订单支付")
    @PostMapping(value = "/finishOrder")
    public Response<String> finishOrder(@RequestParam(name = "orderId") Long orderId) {
        orderBusiness.finishOrder(orderId);
        return ResponseHelper.success();
    }

    @ApiOperation("取消订单")
    @PostMapping(value = "/cancelOrder")
    public Response<String> cancelOrder(@RequestParam(name = "orderId") Long orderId) {
        orderBusiness.cancelOrder(orderId);
        return ResponseHelper.success();
    }

    @ApiOperation("删除订单")
    @PostMapping(value = "/deleteOrder")
    public Response<String> deleteOrder(@RequestParam(name = "orderId") Long orderId) {
        orderBusiness.deleteMemberOrder(orderId);
        return ResponseHelper.success();
    }

    @ApiOperation("关闭订单")
    @PostMapping(value = "/closedOrder")
    public Response<String> closedOrder(@RequestParam(name = "orderId") Long orderId) {
        orderBusiness.closedOrder(orderId);
        return ResponseHelper.success();
    }
}
