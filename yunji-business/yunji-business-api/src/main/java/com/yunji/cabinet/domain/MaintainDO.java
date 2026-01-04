package com.yunji.cabinet.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.yunji.common.base.BaseDelFlagDO;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.Date;

/**
 * @Project: yunji-cabinet-mall
 * @Package: com.yunji.cabinet.domain
 * @Title: Maintain
 * <p>
 * History:
 * Date                     Version     Author          Summary
 * ============================================================
 * 2024-11-01 14:47:42      V1.0        huaaotian       新建类
 */
@EqualsAndHashCode(callSuper = true)
@Data
@TableName("tl_maintain")
public class MaintainDO extends BaseDelFlagDO {

    @ApiModelProperty("维护ID")
    @TableId(type = IdType.AUTO)
    private Long maintainId;

    @ApiModelProperty("员工ID")
    private Long staffId;

    @ApiModelProperty("员工姓名")
    private String staffName;

    @ApiModelProperty("员工手机号")
    private String staffTel;

    @ApiModelProperty("货柜ID")
    private Long containerId;

    @ApiModelProperty("芯片Imei")
    private String chipImei;

    @ApiModelProperty("补货数量")
    private Integer cargoNums;

    @ApiModelProperty("维护类型")
    private Integer maintainType;

    @ApiModelProperty("开始时间")
    private Date startTime;

    @ApiModelProperty("结束时间")
    private Date endTime;

    @ApiModelProperty("维护状态 0-未完成 1-已完成")
    private Integer maintainStatus;

    @ApiModelProperty("备注")
    private String remarks;

}