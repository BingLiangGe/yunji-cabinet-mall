package com.yunji.order.vo;

import io.swagger.annotations.ApiModelProperty;

import java.io.Serializable;

/**
 * @Project: yunji-cabinet-mall
 * @Package: com.yunji.order.vo
 * @Title: OrderVO
 * @Description: 创建订单参数
 * <p>
 * History:
 * Date                     Version     Author          Summary
 * ============================================================
 * 2024-04-13 18:14:59      V1.0        XiaoZhang       新建类
 */
public class OrderVO implements Serializable {
    private static final long serialVersionUID = -8332773172606799105L;

    @ApiModelProperty(value = "支付方式(1:钱包支付;2:微信支付;3:阿里支付;) 默认: 2: 微信支付")
    private Integer payMode = 2;

    @ApiModelProperty(value = "货柜QRCode", required = true)
    private String qrcode;

    @ApiModelProperty(value = "货柜格子号", required = true)
    private Integer ordinal;

    @ApiModelProperty(value = "优惠券ID")
    private Long couponId;

    public Integer getPayMode() {
        return payMode;
    }

    public void setPayMode(Integer payMode) {
        this.payMode = payMode;
    }

    public String getQrcode() {
        return qrcode;
    }

    public void setQrcode(String qrcode) {
        this.qrcode = qrcode;
    }

    public Integer getOrdinal() {
        return ordinal;
    }

    public void setOrdinal(Integer ordinal) {
        this.ordinal = ordinal;
    }

    public Long getCouponId() {
        return couponId;
    }

    public void setCouponId(Long couponId) {
        this.couponId = couponId;
    }

    @Override
    public String toString() {
        return "OrderVO{" + "payMode=" + payMode + ", qrcode='" + qrcode + '\'' + ", ordinal=" + ordinal + '}';
    }
}
