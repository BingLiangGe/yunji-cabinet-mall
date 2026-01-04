package com.yunji.web.order;

import com.google.common.collect.Lists;
import com.yunji.common.annotation.Log;
import com.yunji.common.base.BaseController;
import com.yunji.common.base.response.Response;
import com.yunji.common.base.response.ResponseHelper;
import com.yunji.common.enums.common.BusinessType;
import com.yunji.common.utils.ExcelUtil;
import com.yunji.order.bo.OrderScaleBO;
import com.yunji.order.business.OrderBusiness;
import com.yunji.order.convert.OrderConvert;
import com.yunji.order.domain.OrderDO;
import com.yunji.order.dto.OrderPageDTO;
import com.yunji.system.context.SystemContext;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.validation.Valid;
import java.util.List;

/**
 * @Project: yunji-cabinet-mall
 * @Package: com.yunji.web.order
 * @Title: OrderController
 * @Description: 订单后台信息
 * <p>
 * History:
 * Date                     Version     Author          Summary
 * ============================================================
 * 2024-04-08 16:02:36      V1.0        XiaoZhang       新建类
 */
@Api(tags = "管理端-订单模块")
@RestController
@RequestMapping("/container/order")
public class OrderController extends BaseController {
    @Resource
    private OrderBusiness orderBusiness;

    @ApiOperation("解冻冻结金额-后端测试用")
    @GetMapping("/settlements/{orderId}")
    public Response<Boolean> settlements(@PathVariable("orderId") Long orderId) {
        OrderDO order = orderBusiness.getOrderById(orderId);
        OrderScaleBO orderScaleBO = OrderConvert.buildOrderScaleBO(order);
        orderBusiness.settlements(orderScaleBO);
        return ResponseHelper.success();
    }


    @ApiOperation("查询订单列表")
    @GetMapping("/list")
    public Response<List<OrderDO>> list(@Valid OrderPageDTO param) {
        List<OrderDO> list = orderBusiness.orderScopeList(param);
        return ResponseHelper.successWithPage(list);
    }

    @ApiOperation("导出订单列表")
    @PostMapping("/export")
    public void export(OrderPageDTO param) {
        param.setExport(true);
        List<OrderDO> list = orderBusiness.orderScopeList(param);
        ExcelUtil<OrderDO> util = new ExcelUtil<>(OrderDO.class);
        List<String> fieldList = Lists.newArrayList("updateTime", "updateName", "remarks", "createBy",
                "createName", "updateBy", "createTime");
        if (!SystemContext.isPlate())
            fieldList.add("costPrice");
        if (SystemContext.isSite()) {
            fieldList.add("agentName");
            fieldList.add("agentPhone");
            fieldList.add("agentScale");
        }
        util.hideColumn(fieldList);
        util.exportExcel(response, list, "订单数据");
    }

    @ApiOperation("获取订单详细信息")
    @GetMapping(value = "/{id}")
    public Response<OrderDO> getInfo(@PathVariable("id") Long id) {
        return ResponseHelper.success(orderBusiness.selectOrder(id));
    }

    @ApiOperation("修改订单")
    @Log(title = "订单", businessType = BusinessType.UPDATE)
    @PutMapping
    public Response<String> edit(@RequestBody OrderDO order) {
        orderBusiness.updateOrder(order);
        return ResponseHelper.success();
    }

    @ApiOperation("删除订单")
    @Log(title = "订单", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public Response<String> remove(@PathVariable Long[] ids) {
        orderBusiness.deleteOrder(ids);
        return ResponseHelper.success();
    }

    /**
     * ------------------------------------------ 搜索栏 ------------------------------------------
     */
    @ApiOperation("顾客姓名匹配搜索")
    @GetMapping("/searchMemberName")
    public Response<List<String>> searchMemberName(@RequestParam("memberName") String memberName) {
        return ResponseHelper.successWithPage(orderBusiness.searchUserName(memberName));
    }

    @ApiOperation("顾客手机号匹配搜索")
    @GetMapping("/searchMemberPhone")
    public Response<List<String>> searchMemberPhone(@RequestParam("memberPhone") String memberPhone) {
        return ResponseHelper.successWithPage(orderBusiness.searchMemberPhone(memberPhone));
    }

    @ApiOperation("商品名称匹配搜索")
    @GetMapping("/searchProductName")
    public Response<List<String>> searchProductName(@RequestParam("productName") String productName) {
        return ResponseHelper.successWithPage(orderBusiness.searchProductPhone(productName));
    }

    @ApiOperation("货柜名称匹配搜索")
    @GetMapping("/searchContainerName")
    public Response<List<String>> searchContainerName(@RequestParam("containerName") String containerName) {
        return ResponseHelper.successWithPage(orderBusiness.searchContainerName(containerName));
    }

    @ApiOperation("代理名称匹配搜索")
    @GetMapping("/searchAgentName")
    public Response<List<String>> searchAgentName(@RequestParam("agentName") String agentName) {
        return ResponseHelper.successWithPage(orderBusiness.searchAgentName(agentName));
    }

    @ApiOperation("网点名称匹配搜索")
    @GetMapping("/searchSiteName")
    public Response<List<String>> searchSiteName(@RequestParam("siteName") String siteName) {
        return ResponseHelper.successWithPage(orderBusiness.searchSiteName(siteName));
    }
}
