package com.yunji.order.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.yunji.common.annotation.Excel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

/**
 * @author : peter-zhu
 * @date : 2024/12/21 13:56
 * @description : TODO
 **/
@Data
public class RefundVO {
    @Excel(name = "退款ID", width = 15)
    @ApiModelProperty("退款ID")
    private Long refundId;

    @Excel(name = "退款流水号", width = 15)
    @ApiModelProperty("退款流水号")
    private String refundCode;

    @Excel(name = "用户ID", width = 15)
    @ApiModelProperty("用户ID")
    private Long userId;

    @Excel(name = "用户名称", width = 15)
    @ApiModelProperty("用户名称")
    private String userName;

    @Excel(name = "真实姓名", width = 15)
    @ApiModelProperty("真实姓名")
    private String realName;

    @Excel(name = "用户手机号", width = 15)
    @ApiModelProperty("用户手机号")
    private String phone;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "申请时间", dateFormat = "yyyy-MM-dd HH:mm:ss", width = 30)
    @ApiModelProperty("申请时间")
    private Date applyTime;

    @Excel(name = "申请人类型 00-管理员 11-代理商 12-员工 13-网点 21-客户", width = 20)
    @ApiModelProperty("申请人类型 00-管理员 11-代理商 12-员工 13-网点 21-客户")
    private String applicantType;

    @Excel(name = "申请状态", readConverterExp = "1=待审核,2=待退款,3=已驳回,4=退款成功,5=退款失败,6=已关闭", width = 15)
    @ApiModelProperty("申请状态 (1:待审核;2:待退款;3:已驳回;4:退款成功;5:退款失败;6:已关闭)")
    private Integer applyStatus;

    @Excel(name = "申请原因", width = 15)
    @ApiModelProperty("申请原因")
    private String applyReason;

    @ApiModelProperty("是否有商品 0-否 1-是")
    private Integer productExists;

    @ApiModelProperty("柜门是否关闭 0-已关闭 1-未关闭")
    private Integer openStatus;

    @Excel(name = "退款金额", width = 15)
    @ApiModelProperty("退款金额")
    private BigDecimal amount;

    @Excel(name = "审核人ID", width = 15)
    @ApiModelProperty("审核人ID")
    private Long auditor;

    @Excel(name = "审核人名称", width = 15)
    @ApiModelProperty("审核人名称")
    private String auditName;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "审核时间", dateFormat = "yyyy-MM-dd HH:mm:ss", width = 30)
    @ApiModelProperty("审核时间")
    private Date auditTime;

    @ApiModelProperty("货柜号")
    private Integer ordinal;

    @Excel(name = "审核备注", width = 15)
    @ApiModelProperty("审核备注")
    private String auditRemark;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "关闭时间", dateFormat = "yyyy-MM-dd HH:mm:ss", width = 30)
    @ApiModelProperty("关闭时间")
    private Date closedTime;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "完成时间", dateFormat = "yyyy-MM-dd HH:mm:ss", width = 30)
    @ApiModelProperty("完成时间")
    private Date finishTime;

    @ApiModelProperty("顾客openId")
    private String openId;

    @ApiModelProperty(value = "订单ID")
    @Excel(name = "订单ID", width = 5)
    private Long orderId;

    @Excel(name = "订单流水号", width = 20)
    @ApiModelProperty(value = "订单流水号")
    private String orderCode;

    @ApiModelProperty("第三方支付流水号")
    @Excel(name = "第三方支付流水号", width = 30)
    private String payCode;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "支付时间", dateFormat = "yyyy-MM-dd HH:mm:ss", width = 20)
    @ApiModelProperty("支付时间")
    private Date payTime;

    @ApiModelProperty("商品名称")
    @Excel(name = "商品名称", width = 25)
    private String productName;

    @Excel(name = "货柜名称", width = 15)
    @ApiModelProperty("货柜名称")
    private String containerName;

    @Excel(name = "网点名称", width = 15)
    @ApiModelProperty("网点名称")
    private String siteName;


    @Excel(name = "代理名称", width = 15)
    @ApiModelProperty("代理名称")
    private String agentName;

    @ApiModelProperty("商品图片")
    private String albumPics;

    @Excel(name = "实付金额", width = 10)
    @ApiModelProperty("实付金额")
    private BigDecimal actualAmount;

    @ApiModelProperty("开柜状态 (0:未开柜;1:已开柜;)")
    @Excel(name = "开柜状态", readConverterExp = "0=未开柜,1=已开柜", width = 10)
    private Integer openCabinet;

    @Excel(name = "顾客昵称", width = 10)
    @ApiModelProperty("顾客昵称")
    private String memberName;

    @Excel(name = "客户手机号", width = 10)
    private String memberPhone;

}
