package com.yunji.order.dto;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotNull;

/**
 * @Project: yunji-cabinet-mall
 * @Package: com.yunji.order.dto
 * @Title: RefundDTO
 * <p>
 * History:
 * Date                     Version     Author          Summary
 * ============================================================
 * 2024-10-31 14:25:03      V1.0        huaaotian       新建类
 */
@Data
public class RefundDTO {

    @ApiModelProperty("订单ID")
    @NotNull(message = "订单ID不能为空")
    private Long orderId;

    @ApiModelProperty("是否有商品 0-否 1-是")
    @NotNull(message = "请选择是否存在商品")
    private Integer productExists;

    @ApiModelProperty("柜门是否关闭 0-已关闭 1-未关闭")
    @NotNull(message = "请选择柜门是否关闭")
    private Integer openStatus;

    @ApiModelProperty("原因")
    @NotNull(message = "请填写售后原因")
    private String reason;

}