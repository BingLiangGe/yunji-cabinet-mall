package com.yunji.order.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.yunji.common.annotation.Excel;
import com.yunji.common.base.BaseDelFlagDO;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * @Project: yunji-cabinet-mall
 * @Package: com.yunji.order.domain
 * @Title: Scale
 * @Description: 分润信息
 * History:
 * Date						Version			Author			Summary
 * ========================================================================
 * 2024-04-27 17:59:48		V1.0			XiaoZhang		新建类
 */
@EqualsAndHashCode(callSuper = true)
@Data
@TableName("t_scale")
public class ScaleDO extends BaseDelFlagDO implements Serializable {
    private static final long serialVersionUID = -2827123343536970742L;

    @Excel(name = "分润ID")
    @TableId(type = IdType.AUTO)
    @ApiModelProperty(value = "分润ID")
    private Long scaleId;

    @Excel(name = "订单ID")
    @ApiModelProperty(value = "订单ID")
    private Long orderId;

    @Excel(name = "交易ID")
    @ApiModelProperty(value = "交易ID")
    private Long tradeId;

    @Excel(name = "支付金额")
    @ApiModelProperty(value = "支付金额")
    private BigDecimal totalAmount;

    @Excel(name = "实付金额")
    @ApiModelProperty(value = "实付金额")
    private BigDecimal actualAmount;

    @Excel(name = "员工ID")
    @ApiModelProperty(value = "员工ID")
    private Long staffId;

    @Excel(name = "员工名称")
    @ApiModelProperty(value = "员工名称")
    private String staffName;

    @Excel(name = "员工分成方式")
    @ApiModelProperty(value = "员工分成方式")
    private Integer staffScaleType;

    @Excel(name = "员工分成比例")
    @ApiModelProperty(value = "员工分成比例")
    private BigDecimal staffScaleAmount;

    @Excel(name = "员工分润金额")
    @ApiModelProperty(value = "员工分润金额")
    private BigDecimal staffAmount;

    @Excel(name = "员工账户金额")
    @ApiModelProperty(value = "员工账户金额")
    private BigDecimal staffAccountAmount;

    @Excel(name = "经理用户ID")
    @ApiModelProperty(value = "经理用户ID")
    private Long managerId;

    @Excel(name = "经理用户名称")
    @ApiModelProperty(value = "经理用户名称")
    private String managerName;

    @Excel(name = "经理用户分成方式")
    @ApiModelProperty(value = "经理用户分成方式")
    private Integer managerScaleType;

    @Excel(name = "经理用户分成比例")
    @ApiModelProperty(value = "经理用户分成比例")
    private BigDecimal managerScaleAmount;

    @Excel(name = "经理用户分润金额")
    @ApiModelProperty(value = "经理用户分润金额")
    private BigDecimal managerAmount;

    @Excel(name = "经理用户账户金额")
    @ApiModelProperty(value = "经理用户账户金额")
    private BigDecimal managerAccountAmount;

    @Excel(name = "代理ID")
    @ApiModelProperty(value = "代理ID")
    private Long agentId;

    @Excel(name = "代理名称")
    @ApiModelProperty(value = "代理名称")
    private String agentName;

    @Excel(name = "代理分成比例")
    @ApiModelProperty(value = "代理分成比例")
    private BigDecimal agentScaleAmount;

    @Excel(name = "代理分润金额")
    @ApiModelProperty(value = "代理分润金额")
    private BigDecimal agentAmount;

    @Excel(name = "代理账户金额")
    @ApiModelProperty(value = "代理账户金额")
    private BigDecimal agentAccountAmount;

    @Excel(name = "平台分润金额")
    @ApiModelProperty(value = "平台分润金额")
    private BigDecimal platformAmount;

    @Excel(name = "状态")
    @ApiModelProperty(value = "状态")
    private Integer status;
}