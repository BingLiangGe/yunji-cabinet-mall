package com.yunji.web.order;

import com.yunji.common.base.BaseController;
import com.yunji.common.base.response.Response;
import com.yunji.common.base.response.ResponseHelper;
import com.yunji.order.business.WechatBusiness;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.Map;

/**
 * @Project: yunji-cabinet-mall
 * @Package: com.yunji.web.order
 * @Title: WechatController
 * @Description: 用户模块微信支付
 * <p>
 * History:
 * Date                     Version     Author          Summary
 * ============================================================
 * 2024-04-13 17:07:01      V1.0        XiaoZhang       新建类
 */
@Api(tags = "三方回调-微信支付")
@RestController
@RequestMapping("/gateway/wechat")
public class WechatController extends BaseController {
    @Resource
    private WechatBusiness business;

    @ApiOperation("商品购买微信回调")
    @PostMapping("/trade/callback")
    public Map<String, Object> payable() {
        return business.payable();
    }

    @ApiOperation("用户退款微信回调")
    @PostMapping("/refund/callback")
    public Map<String, Object> refund() {
        return business.refund();
    }

    @ApiOperation("用户充值微信回调")
    @PostMapping("/recharge/callback")
    public Map<String, Object> recharge() {
        return business.recharge();
    }

    @ApiOperation("用户转账微信宝回调")
    @PostMapping("/payout/callback")
    public Map<String, Object> payout() {
        return business.payout();
    }

    @ApiOperation("用户微信发货")
    @PostMapping("/delivered")
    public Response<String> delivered(Long orderId) {
        business.wechatDelivered(orderId);
        return ResponseHelper.success();
    }
}
