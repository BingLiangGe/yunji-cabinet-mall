package com.yunji.cabinet.vo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

/**
 * @Project: yunji-cabinet-mall
 * @Package: com.yunji.cabinet.vo
 * @Title: MaintainVO
 * <p>
 * History:
 * Date                     Version     Author          Summary
 * ============================================================
 * 2024-11-02 09:56:18      V1.0        huaaotian       新建类
 */
@Data
public class MaintainVO {

    @ApiModelProperty("维护ID")
    @TableId(type = IdType.AUTO)
    private Long maintainId;

    @ApiModelProperty("员工姓名")
    private String staffName;

    @ApiModelProperty("员工手机号")
    private String staffTel;

    @ApiModelProperty("补货数量")
    private Integer cargoNums;

    @ApiModelProperty("开始时间")
    private Date startTime;

    @ApiModelProperty("结束时间")
    private Date endTime;


}