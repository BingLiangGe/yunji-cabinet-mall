package com.yunji.base.dto;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotNull;

/**
 * @Project: yunji-cabinet-mall
 * @Package: com.yunji.user.dto
 * @Title: OperateReadDTO
 * <p>
 * History:
 * Date                     Version     Author          Summary
 * ============================================================
 * 2024-10-31 10:39:11      V1.0        huaaotian       新建类
 */
@Data
public class OperateReadDTO {

    @ApiModelProperty("通知ID")
    @NotNull(message = "通知ID不能为空")
    private Long noticeId;

    @ApiModelProperty("消息类型 0-补货 1-售卖 2-改价 3-预警 4-建议")
    @NotNull(message = "消息类型不能为空")
    private Integer messageType;

    @ApiModelProperty("阅读状态 0-未读 1-已读")
    @NotNull(message = "阅读状态不能为空")
    private Integer readStatus;

}