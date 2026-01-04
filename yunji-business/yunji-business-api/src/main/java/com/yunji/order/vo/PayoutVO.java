package com.yunji.order.vo;

import io.swagger.annotations.ApiModelProperty;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * @Project: yunji-cabinet-mall
 * @Package: com.yunji.order.vo
 * @Title: PayoutVO
 * @Description: 提现申请信息
 * <p>
 * History:
 * Date						Version			Author			Summary
 * ========================================================================
 * 2024-04-22 09:44:42		V1.0			XiaoZhang		新建类
 */
public class PayoutVO implements Serializable {
    private static final long serialVersionUID = 2862238750068001553L;

    @ApiModelProperty(value = "提现渠道 (1、微信支付; 2、阿里支付)", required = true)
    private Integer channel;

    @ApiModelProperty(value = "申请金额", required = true)
    private BigDecimal amount;

    @ApiModelProperty(value = "真实姓名", required = true)
    private String realName;

    @ApiModelProperty(value = "提现账户", required = true)
    private String account;

    public Integer getChannel() {
        return channel;
    }

    public void setChannel(Integer channel) {
        this.channel = channel;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public String getRealName() {
        return realName;
    }

    public void setRealName(String realName) {
        this.realName = realName;
    }

    public String getAccount() {
        return account;
    }

    public void setAccount(String account) {
        this.account = account;
    }

    @Override
    public String toString() {
        return "PayoutVO{" + "channel=" + channel + ", amount=" + amount + ", realName='" + realName + '\'' + ", account=" + account + '}';
    }
}