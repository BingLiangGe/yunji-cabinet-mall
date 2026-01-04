package com.yunji.cabinet.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.yunji.common.annotation.Excel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

;

/**
 * @Project yunji-cabinet-mall
 * @Package com.yunji.cabinet.domain
 * @FileName BindCodeLogs.java
 * @Copyright Copyright © 2024 云集互联. All Rights Reserved
 * Company		com
 * @version 1.0
 * @since JDK 1.8.0_202
 * @CreateTime 2024-03-30 16:03:37
 * @Description 二维码芯片绑定日志信息
 * @Modification Author                    History Time			Version				Description
 * --------------------------------------------------------------------------------
 * Huaaotian				2024-03-30 16:03:37		1.0					1.0 Version
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@TableName("t_bind_code_logs")
public class BindCodeLogsDO    {

    @ApiModelProperty("主键ID")
    @Excel(name = "主键ID")
    @TableId(type = IdType.AUTO)
    private Integer id;

    @ApiModelProperty("随机二维码编码")
    @Excel(name = "随机二维码编码")
    private String randomCode;

    @ApiModelProperty("芯片Sn")
    @Excel(name = "芯片Sn")
    private String chipSn;

    @ApiModelProperty("操作人姓名")
    @Excel(name = "操作人姓名")
    private String operatorName;

    @ApiModelProperty("操作时间")
    @Excel(name = "操作时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date operateTime;

    @ApiModelProperty("操作类型 1-绑定 2-解绑 3-停用")
    @Excel(name = "操作类型 1-绑定 2-解绑 3-停用")
    private Integer operateType;

    @ApiModelProperty("备注")
    private String remark;

    @ApiModelProperty("删除状态 0-未删除 1-已删除")
    private Integer delFlag;

}
