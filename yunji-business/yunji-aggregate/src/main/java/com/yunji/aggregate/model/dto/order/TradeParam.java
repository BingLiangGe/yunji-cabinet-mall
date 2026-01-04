package com.yunji.aggregate.model.dto.order;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.yunji.common.annotation.Excel;
import com.yunji.common.base.PageDTO;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.hibernate.validator.constraints.Length;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
 * @Project: yunji-cabinet-mall
 * @Package: com.yunji.order.vo
 * @Title: TradeParam
 * @Description: 交易列表筛选信息
 * History:
 * Date						Version			Author			Summary
 * ========================================================================
 * 2024-04-27 11:36:14		V1.0			XiaoZhang		新建类
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class TradeParam extends PageDTO implements Serializable {
    private static final long serialVersionUID = 6174976829007549787L;


    @ApiModelProperty(value = "交易ID")
    @TableId(type = IdType.AUTO)
    private Long tradeId;

    @ApiModelProperty(value = "交易流水号")
    @Excel(name = "交易流水号", width = 30)
    private String tradeCode;

    @ApiModelProperty(value = "订单ID")
    private Long orderId;

    @ApiModelProperty(value = "订单流水号")
    @Excel(name = "订单流水号", width = 30)
    private String orderCode;

    @ApiModelProperty("交易模式 0-订单 1-提现 2-退款")
    private Integer tradeMode;

    @ApiModelProperty(value = "交易类型(11:商品购买;12:钱包充值;13:钱包提现;13:商品退款;21:代理费用;22:员工分成;23:产品收益;24:代理费用退款;25:员工分成退款;26:商品收益退款;)")
    @Excel(name = "交易类型", readConverterExp = "11=免费,12=钱包充值,13=钱包提现,21=代理费用,22=员工分成,23=产品收益,24:代理费用退款,25=员工分成退款,26=商品收益退款")
    private Integer tradeType;

    @Excel(name = "支付金额", width = 10)
    @ApiModelProperty("支付金额")
    private BigDecimal amount;

    @Excel(name = "账户余额", width = 10)
    @ApiModelProperty("账户余额")
    private BigDecimal accountAmount;

    @ApiModelProperty("支付类型 (0:支出;1:收入; 注: 以个人钱包支出收入判断)")
    private Integer payType;

    @ApiModelProperty("支付方式 (0:余额支付;1:微信支付;2:阿里支付;)")
    private Integer payMode;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "支付时间", dateFormat = "yyyy-MM-dd HH:mm:ss", width = 30)
    @ApiModelProperty("支付时间")
    private Date payTime;

    @ApiModelProperty("第三方支付流水号")
    private String payCode;

    @ApiModelProperty("用户ID")
    private Long userId;

    @Excel(name = "用户名称", width = 15)
    @ApiModelProperty("用户名称")
    @Length(message = "账号名称不能超过{max}个字节", max = 15)
    private String userName;

    @ApiModelProperty("用户类型")
    private String userType;

    @ApiModelProperty("用户昵称")
    private String nickName;

    @ApiModelProperty("真实姓名")
    private String realName;

    @ApiModelProperty("用户电话")
    private String phone;

    @ApiModelProperty("openId")
    private String openId;

    @Excel(name = "分成方式", readConverterExp = "0=免费,1=比例分成,2=固定金额", width = 15)
    @ApiModelProperty("分成方式 0:免费;1:比例分成;2:固定金额;")
    private Integer scaleType;

    @Excel(name = "分成金额", width = 10)
    @ApiModelProperty("分成金额")
    private BigDecimal scaleAmount;

    @ApiModelProperty("交易状态 (1:待支付;2:已入账;3:已驳回;4:支付成功(已转账);5:支付失败;6:支付关闭;)")
    private Integer tradeStatus;

    @ApiModelProperty("申请原因")
    private String applyReason;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @ApiModelProperty("申请时间")
    private Date applyTime;

    @ApiModelProperty("审核人ID")
    private Long auditor;

    @ApiModelProperty("审核人名称")
    private String auditName;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @ApiModelProperty("审核时间")
    private Date auditTime;

    @ApiModelProperty("审核备注")
    private String auditRemark;

    @ApiModelProperty("删除状态 (0:未删除;1:已删除;)")
    private Integer delFlag;

    @ApiModelProperty("三方请求描述信息")
    private String content;

    @ApiModelProperty("三方支付响应信息")
    private String results;

    @ApiModelProperty("交易异常信息")
    private String message;

    @ApiModelProperty("网点ID")
    private Long siteId;

    @ApiModelProperty("货柜ID")
    private Long containerId;

    @ApiModelProperty("商品ID")
    private Long productId;

    @Excel(name = "低的实付金额", width = 15)
    @ApiModelProperty("低的实付金额")
    private BigDecimal minAmount;

    @Excel(name = "高的支付金额", width = 15)
    @ApiModelProperty("高的支付金额")
    private BigDecimal maxAmount;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "低的支付时间", dateFormat = "yyyy-MM-dd HH:mm:ss", width = 30)
    @ApiModelProperty("低的支付时间")
    private Date startPayTime;

    private Date createTime;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "高的支付时间", dateFormat = "yyyy-MM-dd HH:mm:ss", width = 30)
    @ApiModelProperty("高的支付时间")
    private Date closePayTime;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "低的创建时间", dateFormat = "yyyy-MM-dd HH:mm:ss", width = 30)
    @ApiModelProperty("低的创建时间")
    private Date startCreateTime;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "高的创建时间", dateFormat = "yyyy-MM-dd HH:mm:ss", width = 30)
    @ApiModelProperty("高的创建时间")
    private Date closeCreateTime;

    @ApiModelProperty("用户昵称")
    @Excel(name = "用户昵称", width = 15)
    private String memberName;

    @ApiModelProperty("用户手机号")
    @Excel(name = "用户手机号", width = 15)
    private String memberPhone;

    @ApiModelProperty("商品名称")
    @Excel(name = "商品名称", width = 15)
    @Length(message = "商品名称不能超过{max}个字节", max = 30)
    private String productName;

    @ApiModelProperty("商品类型")
    @Excel(name = "商品类型", width = 15)
    private Integer productType;

    @ApiModelProperty("低的折扣价")
    @Excel(name = "低的折扣价", width = 15)
    private BigDecimal minOnSalePrice;

    @ApiModelProperty("高的折扣价")
    @Excel(name = "高的折扣价", width = 15)
    private BigDecimal maxOnSalePrice;

    @ApiModelProperty("低的销售价")
    @Excel(name = "低的销售价", width = 15)
    private BigDecimal minSalePrice;

    @ApiModelProperty("高的销售价")
    @Excel(name = "高的销售价", width = 15)
    private BigDecimal maxSalePrice;

    @ApiModelProperty("网点名称")
    @Excel(name = "网点名称", width = 15)
    private String siteName;

    @ApiModelProperty("货柜名称")
    @Excel(name = "货柜名称", width = 15)
    @Length(message = "货柜名称不能超过{max}个字符", max = 15)
    private String containerName;

    @ApiModelProperty("货柜二维码")
    @Excel(name = "货柜二维码", width = 15)
    private String qrCode;

    @ApiModelProperty("字符型交易类型")
    private String tradeTypesArray;

    @ApiModelProperty("交易类型合集")
    private int[] typesArray;

    @ApiModelProperty("订单状态字符串")
    private String types;

    @ApiModelProperty("员工ID")
    @Excel(name = "员工ID", width = 15)
    private Long staffId;

    @ApiModelProperty("货柜ID")
    @Excel(name = "货柜ID", width = 15)
    private Long[] containerIds;

    @ApiModelProperty("商品ID")
    @Excel(name = "商品ID", width = 15)
    private Long[] productIds;

    @ApiModelProperty("代理ID")
    @Excel(name = "代理ID", width = 15)
    private Long agentId;

    @ApiModelProperty("所属ID")
    private Long belongId;

    @ApiModelProperty("父属Id")
    private Long parentId;

    @ApiModelProperty("用户Id")
    @Excel(name = "用户ID", width = 15)
    private Long[] userIds;

    @ApiModelProperty("用户类型Types")
    @Excel(name = "用户类型Types", width = 15)
    private String[] userTypes;

    @ApiModelProperty("查询字段")
    private String searchField;
}