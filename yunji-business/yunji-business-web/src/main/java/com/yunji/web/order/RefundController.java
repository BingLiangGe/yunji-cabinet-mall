package com.yunji.web.order;

import com.yunji.common.annotation.Log;
import com.yunji.common.base.BaseController;
import com.yunji.common.base.response.Response;
import com.yunji.common.base.response.ResponseHelper;
import com.yunji.common.constant.LogicCode;
import com.yunji.common.enums.common.BusinessType;
import com.yunji.order.business.RefundBusiness;
import com.yunji.order.dto.RefundPageDTO;
import com.yunji.order.emuns.TradeStatus;
import com.yunji.order.vo.RefundVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.util.Assert;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.validation.Valid;
import java.math.BigDecimal;
import java.util.List;

/**
 * @Package com.yunji.web.order
 * FileName:	RefundController.java
 * Copyright:	Copyright © 2024 云集互联 All Rights Reserved
 * Company:		云集互联
 * @version: 1.0
 * @since: JDK 1.8.0_202
 * Create at:   2024-04-22 00:41:10
 * Description:
 * 商品退货
 * Modification History:
 * Author					Date					Version         Description
 * -------------------------------------------------------------------------------------
 * xiaozhang0803@163.com	2024-04-22 00:41:10     1.0             1.0 Version
 */
@Api(tags = "管理端-退款模块")
@RestController
@RequestMapping("/container/refund/")
public class RefundController extends BaseController {
    @Resource
    private RefundBusiness refundBusiness;

    @ApiOperation("申请退款列表")
    @GetMapping("/list")
    public Response<List<RefundVO>> refundList(@Valid RefundPageDTO param) {
        List<RefundVO> list = refundBusiness.searchRefund(param);
        return ResponseHelper.successWithPage(list);
    }

    @ApiOperation("同意退款")
    @Log(title = "订单", businessType = BusinessType.UPDATE)
    @GetMapping("/agreeRefund")
    public Response<String> agreeRefund(@RequestParam(name = "orderId") Long orderId, @RequestParam(name = "amount") BigDecimal amount, @RequestParam(name = "backStock") Integer backStock) {
        refundBusiness.auditRefund(orderId, TradeStatus.DEPOSIT.getCode(), amount, null, backStock);
        return ResponseHelper.success("审核成功");
    }

    @ApiOperation("拒绝退款")
    @Log(title = "订单", businessType = BusinessType.UPDATE)
    @GetMapping("/rejectRefund")
    public Response<String> rejectRefund(@RequestParam(name = "orderId") Long orderId, @RequestParam(name = "reason") String reason) {
        refundBusiness.auditRefund(orderId, TradeStatus.REJECTED.getCode(), null, reason, LogicCode.NO);
        return ResponseHelper.success("审核成功");
    }

    @ApiOperation("主动退款")
    @Log(title = "订单", businessType = BusinessType.UPDATE)
    @GetMapping("/operateRefund")
    public Response<String> operateRefund(@RequestParam(name = "orderId") Long orderId) {
        refundBusiness.operateRefund(orderId);
        return ResponseHelper.success("操作成功");
    }


    /**
     * ------------------------------------------ 搜索栏 ------------------------------------------
     */

    @ApiOperation("顾客姓名匹配搜索")
    @GetMapping("/searchMemberName")
    public Response<List<String>> searchMemberName(@RequestParam("memberName") String memberName) {
        Assert.isTrue(memberName.length() <= 15, "输入的顾客姓名不合规");
        return ResponseHelper.successWithPage(refundBusiness.searchMemberName(memberName));
    }

    @ApiOperation("顾客手机号匹配搜索")
    @GetMapping("/searchMemberPhone")
    public Response<List<String>> searchMemberPhone(@RequestParam("memberPhone") String memberPhone) {
        Assert.isTrue(memberPhone.length() <= 11, "输入的顾客手机号不合规");
        return ResponseHelper.successWithPage(refundBusiness.searchMemberPhone(memberPhone));
    }

    @ApiOperation("商品名称匹配搜索")
    @GetMapping("/searchProductName")
    public Response<List<String>> searchProductName(@RequestParam("productName") String productName) {
        Assert.isTrue(productName.length() <= 30, "输入的商品名称不合规");
        return ResponseHelper.successWithPage(refundBusiness.searchProductName(productName));
    }

    @ApiOperation("货柜名称匹配搜索")
    @GetMapping("/searchContainerName")
    public Response<List<String>> searchContainerName(@RequestParam("containerName") String containerName) {
        Assert.isTrue(containerName.length() <= 15, "输入的货柜名称不合规");
        return ResponseHelper.successWithPage(refundBusiness.searchContainerName(containerName));
    }
}