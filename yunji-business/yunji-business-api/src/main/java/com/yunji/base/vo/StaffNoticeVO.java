package com.yunji.base.vo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.yunji.cabinet.domain.CabinetCell;
import com.yunji.cabinet.vo.CabinetCellVO;
import com.yunji.common.annotation.Excel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;
import java.util.List;

/**
 * @Project: yunji-cabinet-mall
 * @Package: com.yunji.staff.entity.vo
 * @Title: StaffNoticeVo
 * @Description: TODO:
 * <p>
 * History:
 * Date                     Version     Author          Summary
 * ============================================================
 * 2024-04-15 17:52:15      V1.0        huaaotian       新建类
 */
@Data
public class StaffNoticeVO {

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

    @Excel(name = "删除状态", readConverterExp = "0=未删除,1=已删除", width = 15)
    @ApiModelProperty("删除状态 (0:未删除;1:已删除;)")
    private Integer status;

    @Excel(name = "货柜地址", width = 15)
    @ApiModelProperty("货柜地址")
    private String region;

    @Excel(name = "货柜详细地址", width = 15)
    @ApiModelProperty("货柜详细地址")
    private String address;

    @Excel(name = "当前存在格子序号", width = 15)
    @ApiModelProperty("当前存在格子序号")
    private String currentOrdinal;

    @Excel(name = "货柜qrcode", width = 15)
    @ApiModelProperty("货柜qrcode")
    private String qrcode;

    @Excel(name = "货柜ID", width = 15)
    @ApiModelProperty("货柜ID")
    private Long containerId;

    @Excel(name = "货柜名称", width = 15)
    @ApiModelProperty("货柜名称")
    private String containerName;

    @Excel(name = "空格数量", width = 15)
    @ApiModelProperty("空格数量")
    private Integer emptyCellNums;

    @Excel(name = "格子详情", width = 15)
    @ApiModelProperty("格子详情")
    private List<CabinetCellVO> cells;

    @ApiModelProperty("公告标题")
    private String noticeTitle;

    @Excel(name = "站点名称", width = 15)
    @ApiModelProperty("站点名称")
    private String siteName;

    @ApiModelProperty("公告类型(1:通知;2:公告;)")
    private String noticeType;

    @ApiModelProperty("公告内容")
    private String noticeContent;

    @ApiModelProperty("创建时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date createTime;
}