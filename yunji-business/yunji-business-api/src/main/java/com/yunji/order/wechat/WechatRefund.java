package com.yunji.order.wechat;

import io.swagger.annotations.ApiModelProperty;

import java.io.Serializable;

/**
 * @Project: yunji-cabinet-mall
 * @Package: com.yunji.order.payable
 * @Title: WechatRefund
 * @Description: 微信退款信息
 * <p>
 * History:
 * Date                     Version     Author          Summary
 * ============================================================
 * 2024-04-14 15:00:29      V1.0        XiaoZhang       新建类
 */
public class WechatRefund implements Serializable {
    private static final long serialVersionUID = 6051403988386972093L;

    @ApiModelProperty(name = "微信退款流水号")
    private String refundId;
    @ApiModelProperty(name = "微信支付流水号")
    private String tradeId;
    @ApiModelProperty(name = "退款流水号")
    private String refundCode;
    @ApiModelProperty(name = "交易流水号")
    private String tradeCode;
    @ApiModelProperty(name = "渠道")
    private String channel;
    @ApiModelProperty(name = "顾客账户")
    private String userAccount;
    @ApiModelProperty(name = "状态")
    private String status;
    @ApiModelProperty(name = "折扣退款")
    private Long discountRefund;
    @ApiModelProperty(name = "合计")
    private Long total;
    @ApiModelProperty(name = "退款")
    private Long refund;
    @ApiModelProperty(name = "付款人合计")
    private Long payerTotal;
    @ApiModelProperty(name = "付款人退款")
    private Long payerRefund;
    @ApiModelProperty(name = "结算合计")
    private Long settleTotal;
    @ApiModelProperty(name = "结算退款")
    private Long settleRefund;

    public String getRefundId() {
        return refundId;
    }

    public void setRefundId(String refundId) {
        this.refundId = refundId;
    }

    public String getTradeId() {
        return tradeId;
    }

    public void setTradeId(String tradeId) {
        this.tradeId = tradeId;
    }

    public String getRefundCode() {
        return refundCode;
    }

    public void setRefundCode(String refundCode) {
        this.refundCode = refundCode;
    }

    public String getTradeCode() {
        return tradeCode;
    }

    public void setTradeCode(String tradeCode) {
        this.tradeCode = tradeCode;
    }

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public String getUserAccount() {
        return userAccount;
    }

    public void setUserAccount(String userAccount) {
        this.userAccount = userAccount;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Long getDiscountRefund() {
        return discountRefund;
    }

    public void setDiscountRefund(Long discountRefund) {
        this.discountRefund = discountRefund;
    }

    public Long getTotal() {
        return total;
    }

    public void setTotal(Long total) {
        this.total = total;
    }

    public Long getRefund() {
        return refund;
    }

    public void setRefund(Long refund) {
        this.refund = refund;
    }

    public Long getPayerTotal() {
        return payerTotal;
    }

    public void setPayerTotal(Long payerTotal) {
        this.payerTotal = payerTotal;
    }

    public Long getPayerRefund() {
        return payerRefund;
    }

    public void setPayerRefund(Long payerRefund) {
        this.payerRefund = payerRefund;
    }

    public Long getSettleTotal() {
        return settleTotal;
    }

    public void setSettleTotal(Long settleTotal) {
        this.settleTotal = settleTotal;
    }

    public Long getSettleRefund() {
        return settleRefund;
    }

    public void setSettleRefund(Long settleRefund) {
        this.settleRefund = settleRefund;
    }
}
