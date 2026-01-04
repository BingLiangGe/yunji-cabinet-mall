package com.yunji.coupon.dto;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotNull;

/**
 * @author : peter-zhu
 * @date : 2024/10/29 22:11
 * @description : TODO
 **/
@Data
public class OptimalCouponDTO {
    @ApiModelProperty("售卖柜id")
    @NotNull(message = "售卖柜不能为空")
    private Long cabinetId;
    @ApiModelProperty("格子号")
    @NotNull(message = "格子号不能为空")
    private Integer ordinal;
    @ApiModelProperty("网点id")
    @NotNull(message = "网点不能为空")
    private Long siteId;
}
