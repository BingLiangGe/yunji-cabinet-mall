package com.yunji.common.model.dto;

import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @Project: yunji-cabinet-mall
 * @Package: com.yunji.common.sms.dto
 * @Title: SmsDTO
 * <p>
 * History:
 * Date                     Version     Author          Summary
 * ============================================================
 * 2024-10-11 16:20:23      V1.0        huaaotian       新建类
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class SmsDTO {

    @ApiModelProperty(value = "邮箱/手机号", required = true)
    private String number;

    @ApiModelProperty("号码类型 0-手机号 1-邮箱")
    private Integer type;

    @ApiModelProperty("模板类型")
    private Integer templateType;

}