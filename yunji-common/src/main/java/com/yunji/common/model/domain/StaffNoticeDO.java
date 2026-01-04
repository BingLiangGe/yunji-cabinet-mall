package com.yunji.common.model.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.yunji.common.annotation.Excel;
import com.yunji.common.base.BaseDO;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;
import java.util.Date;

;

/**
 * @Project: yunji-cabinet-mall
 * @Package: com.yunji.user.domain
 * @Title: StaffNotice
 * @Description: 员工通知信息
 * History:
 * Date                     Version     Author          Summary
 * ============================================================
 * 2024-04-13 09:27:10      V1.0        XiaoZhang       新建类
 */
@EqualsAndHashCode(callSuper = true)
@Data
@TableName("staff_notice")
public class StaffNoticeDO extends BaseDO implements Serializable {
    private static final long serialVersionUID = 6796458360648051477L;

    @ApiModelProperty("员工消息ID")
    @Excel(name = "员工消息ID", width = 15)
    @TableId(type = IdType.AUTO)
    private Long messageId;

    @ApiModelProperty("用户类型")
    @Excel(name = "用户类型", width = 15)
    private String userType;

    @Excel(name = "通知ID", readConverterExp = "0-未读,1-已读", width = 15)
    @ApiModelProperty("通知ID")
    private Long noticeId;

    @Excel(name = "员工ID", width = 15)
    @ApiModelProperty("员工ID")
    private Long staffId;

    @Excel(name = "代理商ID", width = 15)
    @ApiModelProperty("代理商ID")
    private Long agentId;

    @Excel(name = "站点ID", width = 15)
    @ApiModelProperty("站点ID")
    private Long siteId;

    @Excel(name = "经理用户ID", width = 15)
    @ApiModelProperty("经理用户ID")
    private Long managerId;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "阅读时间", dateFormat = "yyyy-MM-dd HH:mm:ss", width = 30)
    @ApiModelProperty("阅读时间")
    private Date readTime;

    @Excel(name = "阅读状态", readConverterExp = "0-未读,1-已读", width = 15)
    @ApiModelProperty("阅读状态 0:未读;1:已读;")
    private Integer readStatus;

    @Excel(name = "消息类型", width = 15)
    @ApiModelProperty("消息类型")
    private Integer messageType;

    @Excel(name = "状态", width = 15)
    @ApiModelProperty("状态")
    private Integer status;
}
