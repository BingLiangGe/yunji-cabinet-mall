package com.yunji.app.order;

import com.yunji.common.base.response.Response;
import com.yunji.common.base.response.ResponseHelper;
import com.yunji.common.model.dto.LoginInfo;
import com.yunji.common.utils.bean.BeanUtils;
import com.yunji.order.business.RefundBusiness;
import com.yunji.order.dto.RefundDTO;
import com.yunji.system.context.SystemContext;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.util.Assert;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.validation.Valid;

/**
 * @Package com.yunji.app.order
 * FileName:	GateWayRefundController.java
 * Copyright:	Copyright © 2024 云集互联 All Rights Reserved
 * Company:		云集互联
 * @version: 1.0
 * @since: JDK 1.8.0_202
 * Create at:   2024-04-23 18:39:52
 * Description:
 * 移动端-退款模块
 * Modification History:
 * Author					Date						Version			Description
 * --------------------------------------------------------------------------------
 * XiaoZhang				2024-04-23 18:39:52			1.0				1.0 Version
 */
@RestController
@Api(tags = "移动端-退款模块")
@RequestMapping("/gateway/refund/")
public class GateWayRefundController {

    @Resource
    private RefundBusiness refundBusiness;

    @ApiOperation("退款申请")
    @PostMapping(value = "/addRefund")
    public Response<String> create(@Valid @RequestBody RefundDTO dto) {
        LoginInfo user = SystemContext.getUser();
        Assert.isTrue(BeanUtils.isNotNull(user), "请先登录后再操作");
        refundBusiness.createRefund(dto);
        return ResponseHelper.success();
    }

    @ApiOperation("关闭申请")
    @PostMapping(value = "/closeRefund")
    public Response<String> close(@RequestParam(name = "refundId") Long refundId, @RequestParam(name = "reason") String reason) {
        LoginInfo user = SystemContext.getUser();
        Assert.isTrue(BeanUtils.isNotNull(user), "请先登录后再操作");
        refundBusiness.closedRefund(refundId);
        return ResponseHelper.success();
    }
}