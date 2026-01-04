package com.yunji.cabinet.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.yunji.common.annotation.Excel;
import com.yunji.common.base.BaseDelFlagDO;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * @Project yunji-cabinet-mall
 * @Package com.yunji.cabinet.domain
 * @FileName CabinetCell.java
 * @Copyright Copyright © 2024 云集互联. All Rights Reserved
 * Company		com
 * @version 1.0
 * @since JDK 1.8.0_202
 * @CreateTime 2024-04-08 17:43:43
 * @Description 货柜格子信息
 * @Modification Author                    History Time			Version				Description
 * --------------------------------------------------------------------------------
 * XiaoZhang				2024-04-08 17:43:43		1.0					1.0 Version
 */
@ApiModel(value = "t_container_cell", description = "货柜格子信息")
@Data
@TableName("t_container_cell")
public class CabinetCell extends BaseDelFlagDO implements Serializable {
    private static final long serialVersionUID = -6138070539751882546L;

    @ApiModelProperty("主键ID")
    @Excel(name = "主键ID", width = 15)
    @TableId(type = IdType.AUTO)
    private Long cellId;

    @ApiModelProperty(value = "货柜ID")
    @Excel(name = "货柜ID", width = 15)
    private Long containerId;

    @ApiModelProperty(value = "商品ID", required = true)
    @Excel(name = "商品ID", width = 15)
    private Long productId;

    @ApiModelProperty(value = "格子号", required = true)
    @Excel(name = "格子号", width = 15)
    private Integer ordinal;

    @ApiModelProperty("开锁状态(0-开启 1-关闭)")
    @Excel(name = "开锁状态(0-开启 1-关闭)", width = 15)
    @TableField("`unlock`")
    private Integer unlock;

    @ApiModelProperty("格子状态 0-无商品 1-有商品")
    @Excel(name = "格子状态 0-无商品 1-有商品", width = 15)
    private Integer status;

    @ApiModelProperty("消息发送 0-未发送 1-已发送")
    private Integer sendStatus;

    @ApiModelProperty(value = "状态最后更新时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date statusUpdateTime;

}
