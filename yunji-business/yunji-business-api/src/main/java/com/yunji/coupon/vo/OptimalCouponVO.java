package com.yunji.coupon.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

/**
 * @author : peter-zhu
 * @date : 2024/10/29 16:45
 * @description : TODO
 **/
@AllArgsConstructor
@NoArgsConstructor
@Data
public class OptimalCouponVO {
    @ApiModelProperty("原价格")
    private BigDecimal price;
    @ApiModelProperty("折扣后的价格")
    private BigDecimal discountAmount;
    @ApiModelProperty("优惠券的价格")
    private BigDecimal coupleAmount;
    @ApiModelProperty("(实付价)折扣后的价格再减去优惠券的价格")
    private BigDecimal payableAmount;
    @ApiModelProperty("折扣减掉的价")
    private BigDecimal subtractAmount;
    @ApiModelProperty("一共减掉的价")
    private BigDecimal subtractSumAmount;
    @ApiModelProperty("优惠券")
    private CouponVO coupon;
}
