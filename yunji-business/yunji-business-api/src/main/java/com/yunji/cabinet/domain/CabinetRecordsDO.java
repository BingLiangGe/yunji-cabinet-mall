package com.yunji.cabinet.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.yunji.common.annotation.Excel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.validator.constraints.Length;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

;

/**
 * @Project yunji-cabinet-mall
 * @Package com.yunji.cabinet.domain
 * @FileName CabinetRecords.java
 * @Copyright Copyright © 2024 云集互联. All Rights Reserved
 * Company		com
 * @version 1.0
 * @since JDK 1.8.0_202
 * @CreateTime 2024-03-30 16:03:37
 * @Description 货柜日志信息
 * @Modification Author                    History Time			Version				Description
 * --------------------------------------------------------------------------------
 * Huaaotian				2024-03-30 16:03:37		1.0					1.0 Version
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@TableName("t_container_logs")
public class CabinetRecordsDO implements Serializable {
    private static final long serialVersionUID = -6440643442914730595L;

    @TableId(type = IdType.AUTO)
    @Excel(name = "操作ID", width = 15)
    @ApiModelProperty(value = "操作ID")
    private Long operateId;

    @ApiModelProperty(value = "业务类型(0:未知操作;1:货柜操作;2:货柜检查;3:固件版本;4:固件升级;9:心跳信息;)")
    private Integer operateType;

    @ApiModelProperty("行为类型 0-开柜 1-关柜 2-其他")
    @Excel(name = "行为类型 0-开柜 1-关柜 2-其他", width = 15)
    private Integer action;

    @Excel(name = "操作时间", width = 15, dateFormat = "yyyy-MM-dd HH:mm:ss")
    @ApiModelProperty(value = "操作时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date operateTime;

    @Excel(name = "请求参数", width = 15)
    @ApiModelProperty(value = "请求参数")
    private String operateParam;

    @Excel(name = "操作状态", readConverterExp = "0=成功,1=失败", width = 15)
    @ApiModelProperty(value = "操作状态(0:成功;1:失败;)")
    private Integer operateStatus;

    @ApiModelProperty(value = "订单流水号")
    private String orderCode;

    @ApiModelProperty(value = "二维码")
    private String qrcode;

    @Excel(name = "芯片SN", width = 15)
    @ApiModelProperty(value = "芯片SN")
    @Length(message = "芯片Sn不能超过{max}个字符", max = 19)
    private String chipSn;

    @ApiModelProperty(value = "芯片Imei")
    @Length(message = "芯片Imei不能超过{max}个字符", max = 15)
    private String chipImei;

    @ApiModelProperty(value = "用户ID")
    private Long userId;

    @Excel(name = "用户名称", width = 15)
    @ApiModelProperty(value = "用户名称")
    @Length(message = "用户名称不能超过{max}个字符", max = 15)
    private String userName;

    @Excel(name = "用户类别", readConverterExp = "操作人类型(00管理员 01测试 11代理商 12员工 21客户)'", width = 15)
    @ApiModelProperty(value = "用户类别(操作人类型(00管理员 01测试 11代理商 12员工 21客户))")
    private String userType;

    @Excel(name = "用户手机号", width = 15)
    @ApiModelProperty(value = "用户手机号")
    private String phone;

    @ApiModelProperty(value = "模块标题")
    private String title;

    @ApiModelProperty(value = "控制唯一id")
    private String messageId;

    @ApiModelProperty(value = "错误消息")
    private String errorText;

    @ApiModelProperty(value = "返回参数")
    private String resultText;

    @Excel(name = "返回时间", width = 15, dateFormat = "yyyy-MM-dd HH:mm:ss")
    @ApiModelProperty(value = "返回时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date resultTime;

    @Excel(name = "所属ID", width = 15)
    private Long belongId;

    @Excel(name = "父属ID", width = 15)
    @TableField(exist = false)
    private Long parentId;

    @Excel(name = "网点ID", width = 15)
    private Long siteId;

    @ApiModelProperty("网点名称")
    @Excel(name = "网点名称", width = 15)
    @Length(message = "网点名称不能超过{max}个字符", max = 15)
    private String siteName;

    @Excel(name = "货柜ID", width = 15)
    private Long containerId;

    @ApiModelProperty("货柜名称")
    @Excel(name = "货柜名称", width = 15)
    @Length(message = "货柜名称不能超过{max}个字符", max = 15)
    private String containerName;

    @ApiModelProperty("货柜格子号")
    @Excel(name = "货柜格子号", width = 15)
    private Integer ordinal;

    @ApiModelProperty("货柜商品状态 0-无货 1-有货")
    @Excel(name = "货柜商品状态 0-无货 1-有货", width = 15)
    private Integer ordinalStatus;

    @Excel(name = "商品ID", width = 15)
    private Long productId;

    @ApiModelProperty("商品名称")
    @Excel(name = "商品名称", width = 15)
    private String productName;

    @ApiModelProperty("数量")
    @Excel(name = "数量", width = 15)
    private Integer count;

    @ApiModelProperty("折扣价")
    @Excel(name = "折扣价", width = 15)
    private BigDecimal discountPrice;

    @ApiModelProperty("销售价")
    @Excel(name = "销售价", width = 15)
    private BigDecimal price;

    @ApiModelProperty("代理商ID")
    @Excel(name = "代理商ID", width = 15)
    private Long agentId;

    @ApiModelProperty("代理商名称")
    @Excel(name = "代理商名称", width = 15)
    private String agentName;

    @Excel(name = "网点用户ID", width = 15)
    @ApiModelProperty("网点用户ID")
    private Long managerId;

    @Excel(name = "网点用户名称", width = 15)
    @ApiModelProperty("网点用户名称")
    private String managerName;

}
