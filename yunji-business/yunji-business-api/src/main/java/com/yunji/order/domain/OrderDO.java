package com.yunji.order.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.yunji.common.annotation.Excel;
import com.yunji.common.base.BaseDelFlagDO;
import com.yunji.common.utils.bean.BeanUtils;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

/**
 * @Project: yunji-cabinet-mall
 * @Package: com.yunji.order
 * @Title: Order
 * @Description: 订单信息
 * <p>
 * History:
 * Date                     Version     Author          Summary
 * ============================================================
 * 2024-04-10 14:08:49      V1.0        XiaoZhang       新建类
 */
@EqualsAndHashCode(callSuper = true)
@ApiModel(value = "t_order", description = "订单信息")
@TableName("t_order")
@Data
public class OrderDO extends BaseDelFlagDO implements Serializable {
    private static final long serialVersionUID = -6755987965081287226L;

    @TableId(type = IdType.AUTO)
    @ApiModelProperty(value = "订单ID")
    @Excel(name = "订单ID", width = 5)
    private Long orderId;

    @ApiModelProperty(value = "订单所属ID")
    private Long belongId;

    @Excel(name = "订单流水号", width = 20)
    @ApiModelProperty(value = "订单流水号")
    private String orderCode;

    @ApiModelProperty("支付方式 0:余额支付;1:微信支付;2:阿里支付;")
    @Excel(name = "支付方式", readConverterExp = "0=余额支付,1=微信支付,2=阿里支付", width = 10)
    private Integer payMode;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "支付时间", dateFormat = "yyyy-MM-dd HH:mm:ss", width = 20)
    @ApiModelProperty("支付时间")
    private Date payTime;

    @ApiModelProperty("第三方支付流水号")
    @Excel(name = "第三方支付流水号", width = 30)
    private String payCode;

    @ApiModelProperty("原价")
    private BigDecimal totalAmount;

    @ApiModelProperty("折扣价")
    @Excel(name = "网点销售价", width = 10)
    private BigDecimal onSalePrice;

    @Excel(name = "实付金额", width = 10)
    @ApiModelProperty("实付金额")
    private BigDecimal actualAmount;

    @ApiModelProperty("总优惠金额")
    private BigDecimal minusAmount;

    @ApiModelProperty("优惠券折扣总金额")
    @Excel(name = "优惠券金额", width = 10)
    private BigDecimal couponAmount;

    @ApiModelProperty("订单状态 (0:待支付;1:支付成功;2:已完成;3:申请退款;4:退款中;5:已退款;6:支付失败;7:已关闭;)")
    @Excel(name = "交易状态", readConverterExp = "0=待支付,1=支付成功,2=已完成,3=申请退款,4=退款中,5=已退款,6=支付失败,7=已关闭", width = 10)
    private Integer orderStatus;

    @ApiModelProperty("开柜状态 (0:未开柜;1:已开柜;)")
    @Excel(name = "开柜状态", readConverterExp = "0=未开柜,1=已开柜", width = 10)
    private Integer openCabinet;

    @ApiModelProperty("发货状态 (0:未发货;1:已发货;)")
    private Integer sendProduct;

    @ApiModelProperty("清算状态 (0:未清算;1:清算中;9:已清算)")
    @Excel(name = "清算状态", readConverterExp = "0=未清算,1=清算中,9=已清算")
    private Integer settlement;

    @ApiModelProperty(value = "退款ID")
    @Excel(name = "退款ID", width = 5)
    private Long refundId;

    @ApiModelProperty(value = "第三方退款流水号")
    @Excel(name = "第三方退款流水号", width = 20)
    private String refundCode;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @ApiModelProperty("退款时间")
    @Excel(name = "退款时间", dateFormat = "yyyy-MM-dd HH:mm:ss", width = 20)
    private Date refundTime;

    /*--------------------------------------分割线 客户信息--------------------------------------*/
    @ApiModelProperty("顾客ID")
    private Long memberId;

    @ApiModelProperty("顾客昵称")
    private String memberName;

    @ApiModelProperty("顾客电话")
    private String memberPhone;

    @ApiModelProperty("顾客openId")
    private String openId;

    @ApiModelProperty("查看状态 0-可查看 1-不可查看")
    private Integer readStatus;

    /*--------------------------------------分割线 代理信息--------------------------------------*/
    @ApiModelProperty("代理ID")
    private Long agentId;

    @Excel(name = "代理名称", width = 15)
    @ApiModelProperty("代理名称")
    private String agentName;

    @ApiModelProperty("代理电话")
    @Excel(name = "代理电话", width = 15)
    private String agentPhone;

    // 代理提成
    @ApiModelProperty("代理提成")
    @TableField(exist = false)
    @Excel(name = "代理提成", width = 10)
    private BigDecimal agentScale;

    @ApiModelProperty("经理用户ID")
    private Long managerId;

    @ApiModelProperty("经理用户名称")
    private String managerName;

    @ApiModelProperty("员工ID")
    private Long staffId;

    @ApiModelProperty("员工名称")
    private String staffName;

    @ApiModelProperty("员工电话")
    private String staffPhone;


    /*--------------------------------------分割线 网点信息--------------------------------------*/

    @ApiModelProperty("网点ID")
    private Long siteId;

    @Excel(name = "网点名称", width = 15)
    @ApiModelProperty("网点名称")
    private String siteName;

    @ApiModelProperty("经理用户电话")
    @Excel(name = "网点电话", width = 15)
    private String managerPhone;

    @ApiModelProperty("网点提成")
    @Excel(name = "网点提成", width = 10)
    @TableField(exist = false)
    private BigDecimal siteScale;

    @ApiModelProperty("联系人ID")
    private Long contactId;

    @ApiModelProperty("联系人名称")
    private String contactName;

    @ApiModelProperty("联系人电话")
    private String contactPhone;

    // 网点提成

    @ApiModelProperty("省份名称")
    private String provinceName;

    @ApiModelProperty("省份代码")
    private String provinceCode;

    @ApiModelProperty("城市名称")
    private String cityName;

    @ApiModelProperty("城市代码")
    private String cityCode;

    @ApiModelProperty("区县名称")
    private String countyName;

    @ApiModelProperty("区县代码")
    private String countyCode;

    @ApiModelProperty("货柜地址")
    private String region;

    @ApiModelProperty("货柜详细地址")
    private String address;

    /*--------------------------------------分割线 商品信息--------------------------------------*/
    @ApiModelProperty("商品ID")
    private Long productId;

    @ApiModelProperty("商品名称")
    @Excel(name = "商品名称", width = 25)
    private String productName;

    @ApiModelProperty("sku")
    @Excel(name = "商品sku", width = 20)
    private String sku;

    @ApiModelProperty("商品类型")
    private Integer productType;

    @TableField(exist = false)
    private String productTypeName;

    @ApiModelProperty("商品数量")
    private Integer productNums;

    @ApiModelProperty("商品单位")
    private Long productUnits;

    @ApiModelProperty("商品描述")
    private String subTitle;

    @ApiModelProperty("商品图片")
    private String albumPics;

    @ApiModelProperty("销售价")
    @Excel(name = "商品销售价", width = 10)
    private BigDecimal salePrice;

    @ApiModelProperty("成本价")
    @Excel(name = "商品成本价", width = 10)
    private BigDecimal costPrice;


    /*--------------------------------------分割线 货柜信息--------------------------------------*/
    @ApiModelProperty("货柜ID")
    private Long containerId;

    @Excel(name = "货柜名称", width = 15)
    @ApiModelProperty("货柜名称")
    private String containerName;

    @ApiModelProperty(value = "芯片SN")
    private String chipSn;

    @ApiModelProperty(value = "芯片IMEI")
    private String chipImei;

    @ApiModelProperty(value = "二维码Code")
    private String qrCode;

    @Excel(name = "货柜格子序号", width = 15)
    @ApiModelProperty("货柜格子序号")
    private Integer ordinal;

    @ApiModelProperty("关闭类型(0:系统自动关闭;1:人工手动关闭;)")
    private Integer closedType;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @ApiModelProperty("完成时间")
    @Excel(name = "完成时间", dateFormat = "yyyy-MM-dd HH:mm:ss", width = 20)
    private Date finishTime;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @ApiModelProperty("关闭时间")
    @Excel(name = "关闭时间", dateFormat = "yyyy-MM-dd HH:mm:ss", width = 20)
    private Date closedTime;

    @ApiModelProperty("开柜次数")
    private Integer openNums;

    /*--------------------------------------分割线 查询字段--------------------------------------*/

    @ApiModelProperty("字符型订单状态")
    @TableField(exist = false)
    private String orderStatusArray;

    @ApiModelProperty("订单状态数组")
    @TableField(exist = false)
    private int[] statusArray;

    @ApiModelProperty("售后数据")
    @TableField(exist = false)
    private List<RefundDO> refunds;

    @ApiModelProperty("交易单状态")
    @TableField(exist = false)
    private Integer tradeStatus;

    public int[] getStatusArray() {
        if (BeanUtils.isNotNull(getOrderStatusArray())) {
            String[] array = getOrderStatusArray().split("_");
            return Arrays.stream(array).mapToInt(Integer::parseInt).toArray();
        }
        return statusArray;
    }
}
