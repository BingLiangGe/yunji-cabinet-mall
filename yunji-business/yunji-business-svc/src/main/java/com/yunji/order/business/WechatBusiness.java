package com.yunji.order.business;

import com.alibaba.fastjson2.JSONObject;
import com.yunji.common.base.BaseBusiness;
import com.yunji.common.constant.CacheCode;
import com.yunji.common.event.EventConstant;
import com.yunji.common.event.RedissonEventBus;
import com.yunji.common.event.entity.RedissonEvent;
import com.yunji.common.utils.TimeUtils;
import com.yunji.common.utils.bean.BeanUtils;
import com.yunji.order.business.remote.WechatDelivered;
import com.yunji.order.business.remote.WechatPayable;
import com.yunji.order.convert.OrderConvert;
import com.yunji.order.domain.OrderDO;
import com.yunji.order.domain.PayoutDO;
import com.yunji.order.domain.RefundDO;
import com.yunji.order.domain.TradeDO;
import com.yunji.order.emuns.PayState;
import com.yunji.order.emuns.RemoteTypes;
import com.yunji.order.service.OrderService;
import com.yunji.order.service.RequestService;
import com.yunji.order.service.TradeService;
import com.yunji.system.context.SystemUtil;
import com.yunji.system.service.ISysConfigService;
import org.springframework.stereotype.Component;
import org.springframework.util.Assert;

import javax.annotation.Resource;
import java.io.BufferedReader;
import java.io.IOException;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;


/**
 * @Project: yunji-cabinet-mall
 * @Package: com.yunji.order.business
 * @Title: WechatBusiness
 * @Description: 微信业务处理
 * <p>
 * History:
 * Date                     Version     Author          Summary
 * ============================================================
 * 2024-04-11 18:09:27      V1.0        XiaoZhang       新建类
 */
@Component
public class WechatBusiness extends BaseBusiness {
    @Resource
    WechatPayable wechatPayable;
    @Resource
    WechatDelivered wechatDelivered;

    @Resource
    PayoutBusiness payoutBusiness;
    @Resource
    RefundBusiness refundBusiness;
    @Resource
    PayableBusiness payableBusiness;

    @Resource
    RechargeBusiness rechargeBusiness;

    @Resource
    ISysConfigService sysConfigService;

    @Resource
    TradeService tradeService;
    @Resource
    OrderService orderService;

    @Resource
    RequestService requestService;

    private static final String SUCCESS = "SUCCESS";

    /**
     * @return String 回调内容
     * @Title checkSign
     * @Desc 解析回调信息, 并验证签名
     * @Date 2024-04-17 17:20:11
     */
    private String checkSign() throws IOException {
        StringBuilder content = new StringBuilder();
        content.append(request.getHeader("Wechatpay-Timestamp")).append("\n");
        content.append(request.getHeader("Wechatpay-Nonce")).append("\n");

        BufferedReader read = request.getReader();
        StringBuilder build = new StringBuilder();
        String line;
        // 读取响应信息
        while ((line = read.readLine()) != null) {
            build.append(line);
        }
        logs.info("【微信回调】收到回调{}", build);

        content.append(build).append("\n");

        String serial = request.getHeader("Wechatpay-Serial");
        String signature = request.getHeader("Wechatpay-Signature");

        String result = content.toString();
        logs.info("【微信回调】==>验签内容{}", result);
        logs.info("【微信回调】==>序列方式{}", serial);
        logs.info("【微信回调】==>签名信息{}", signature);
        Assert.isTrue(wechatPayable.signVerify(serial, result, signature), "验签失败");

        return build.toString();
    }

    /**
     * @Title handleUpdate
     * @Desc 处理更新信息
     * @Date 2024-04-17 19:22:23
     * @Param updateTrade 更新交易信息
     * @Param updateOrder 更新订单信息
     * @Param trade 原始交易
     */
    private void handleUpdate(TradeDO trade) {
        Long tradeId = trade.getTradeId();
        Long orderId = trade.getOrderId();

        String payCode = trade.getPayCode();
        Date payTime = trade.getPayTime();

        logs.info("【微信回调】交易信息{}订单信息{}微信流水号:{},支付时间:{}", tradeId, orderId, payCode, payTime);
        TradeDO updateTrade = new TradeDO();
        updateTrade.setTradeId(tradeId);
        updateTrade.setPayCode(payCode);
        updateTrade.setPayTime(payTime);
        tradeService.updateTrade(updateTrade);

        logs.info("【微信回调】记录订单{}微信流水号:{}", orderId, payCode);
        OrderDO updateOrder = new OrderDO();
        updateOrder.setOrderId(orderId);
        updateOrder.setPayCode(payCode);
        updateOrder.setPayTime(payTime);
        updateOrder.setFinishTime(new Date());
        orderService.updateOrder(updateOrder);
    }

    /**
     * @return Map<String, Object>
     * @Title payable
     * @Desc 微信交易回调处理
     * @Date 2024-04-17 18:27:31
     */
    public Map<String, Object> payable() {
        Map<String, Object> result = new HashMap<>();
        result.put("code", "FAIL");

        JSONObject json = null;
        boolean flag = false;
        try {
            String content = wechatPayable.decryptTrade(checkSign());
            logs.info("【微信支付回调】解析信息{}", content);
            json = JSONObject.parse(content);
            requestService.updateRequest(json.getString("out_trade_no"), RemoteTypes.WECHAT_JSAPI_PAYABLE.getCode(), json.getString("trade_state"), content);
            logs.info("【微信支付回调】回调解密结果-{}", json);
            Assert.isTrue(BeanUtils.isNotNull(json), "解析失败");
            String wechatState = json.getString("trade_state");
            String wechatContent = PayState.get(wechatState);
            logs.info("【微信支付回调】回调状态{}:{}", wechatState, wechatContent);
            Assert.isTrue(PayState.SUCCESS.getCode().equals(wechatState), "微信支付回调结果失败");
            flag = true;
        } catch (Exception e) {
            logs.info("【微信支付回调】回调解析失败{}", result, e);
        }

        if (!flag) {
            return result;
        }

        logs.info("【微信支付回调】=========业务处理开始=========");
        try {
            String payCode = json.getString("transaction_id");
            String payTime = json.getString("success_time");
            String tradeCode = json.getString("out_trade_no");
            logs.info("【微信支付回调】交易流水号:{},支付流水号{},支付时间{}", tradeCode, payCode, payTime);

            TradeDO trade = tradeService.selectTrade(tradeCode);
            logs.info("【微信支付回调】交易信息:{}", trade);
            if (BeanUtils.isNull(trade)) {
                return result;
            }
            trade.setPayCode(payCode);
            trade.setPayTime(TimeUtils.parseZoneDate(payTime));
            handleUpdate(trade);

            logs.info("【微信支付回调】开始处理分润、开柜、通知");
            payableBusiness.callback(trade);

            logs.info("【微信支付回调】订单重新开柜开始计时");
            String time = sysConfigService.selectConfigByKey("sys.order.openTime");
            Assert.isTrue(BeanUtils.isNotNull(time), "未找到开柜时效");
            redisCache.set(CacheCode.OPEN_ORDER + trade.getOrderId(), 10, Integer.valueOf(time), TimeUnit.MINUTES);

            logs.info("【微信支付回调】=========业务处理完成=========");
            result.put("code", SUCCESS);
        } catch (Exception e) {
            logs.info("【微信支付回调】回调处理失败{}", result, e);
        }
        return result;
    }

    /**
     * @return Map<String, Object>
     * @Title refund
     * @Desc 微信退款回调处理
     * @Date 2024-04-17 18:27:00
     */
    public Map<String, Object> refund() {
        Map<String, Object> result = new HashMap<>();
        result.put("code", "FAIL");

        JSONObject json = null;
        boolean flag = false;
        try {
            String content = wechatPayable.decryptTrade(checkSign());
            logs.info("【微信退款回调】解析信息{}", content);
            json = JSONObject.parse(content);
            requestService.updateRequest(json.getString("out_refund_no"), RemoteTypes.WECHAT_TRADE_REFUND.getCode(), json.getString("refund_status"), content);
            logs.info("【微信退款回调】回调解密结果-{}", json);
            Assert.isTrue(BeanUtils.isNotNull(json), "解析失败");
            String wechatState = json.getString("refund_status");
            String wechatContent = PayState.get(wechatState);
            logs.info("【微信退款回调】回调状态{}:{}", wechatState, wechatContent);
            Assert.isTrue(PayState.SUCCESS.getCode().equals(wechatState), "微信退款回调结果失败");
            flag = true;
        } catch (Exception e) {
            logs.info("【退款回调】回调解析失败{}", result, e);
        }

        if (!flag) {
            return result;
        }

        logs.info("【微信退款回调】=========业务处理开始=========");

        try {
            String payCode = json.getString("refund_id");
            String payTime = json.getString("success_time");
            String refundCode = json.getString("out_refund_no");
            logs.info("【微信退款回调】交易流水号:{},退款流水号{}", refundCode, payCode);

            RefundDO refund = refundBusiness.selectRefund(refundCode);

            RefundDO update = new RefundDO();
            update.setRefundId(refund.getRefundId());
            update.setPayCode(payCode);
            refund.setPayCode(payCode);
            Date d = TimeUtils.parseZoneDate(payTime);
            update.setPayTime(d);
            refund.setPayTime(d);
            refundBusiness.updateRefund(update);

            logs.info("【微信退款回调】退款信息:{}", refund);
            if (BeanUtils.isNull(refund)) {
                return result;
            }

            logs.info("【微信退款回调】开始处理分润、通知");

            refundBusiness.callback(refund);

            logs.info("【微信退款回调】=========业务处理完成=========");
            result.put("code", SUCCESS);
        } catch (Exception e) {
            logs.info("【微信退款回调】回调处理失败{}", result, e);
        }
        return result;
    }

    /**
     * @return Map<String, Object>
     * @Title payout
     * @Desc 用户转账业务处理
     * @Date 2024-04-22 14:23:08.511
     */
    public Map<String, Object> payout() {
        Map<String, Object> result = new HashMap<>();
        result.put("code", "FAIL");
        JSONObject json = null;

        boolean flag = false;
        try {
            String content = wechatPayable.decryptTrade(checkSign());
            logs.info("【微信转账回调】解析信息{}", content);
            json = JSONObject.parse(content);
            logs.info("【微信转账回调】回调解密结果-{}", json);
            Assert.isTrue(BeanUtils.isNotNull(json), "解析失败");
            String wechatState = json.getString("payout_status");
            String wechatContent = PayState.get(wechatState);
            logs.info("【微信转账回调】回调状态{}:{}", wechatState, wechatContent);
            Assert.isTrue(PayState.SUCCESS.getCode().equals(wechatState), "微信转账回调结果失败");
            flag = true;
        } catch (Exception e) {
            logs.info("【微信转账回调】回调解析失败{}", result, e);
        }

        if (!flag) {
            return result;
        }

        logs.info("【微信转账回调】=========业务处理开始=========");

        try {
            String payCode = json.getString("refund_id");
            String payoutCode = json.getString("out_trade_no");
            logs.info("【微信转账回调】交易流水号:{},支付流水号{}", payoutCode, payCode);
            PayoutDO payout = payoutBusiness.selectPayout(payoutCode);
            logs.info("【微信转账回调】微信转账信息:{}", payout);
            if (BeanUtils.isNull(payout)) {
                return result;
            }
            payoutBusiness.callback(payout);
            logs.info("【微信转账回调】=========业务处理完成=========");
            result.put("code", SUCCESS);
        } catch (Exception e) {
            logs.info("【微信转账回调】回调处理失败{}", result, e);
        }
        return result;
    }

    public Map<String, Object> recharge() {
        rechargeBusiness.callback();
        return Collections.emptyMap();
    }

    public void wechatDelivered(Long orderId) {
        OrderDO order = orderService.getOrderById(orderId);
        Assert.isTrue(BeanUtils.isNotNull(order), "未找到订单信息");
        wechatDelivered.wechatLogistics(order);
    }
}

