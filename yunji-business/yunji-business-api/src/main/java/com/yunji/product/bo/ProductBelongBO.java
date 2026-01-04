package com.yunji.product.bo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.yunji.common.annotation.Excel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductBelongBO {
    @Excel(name = "商品ID", width = 15)
    @TableId(type = IdType.AUTO)
    private Long id;

    @ApiModelProperty("sku")
    private String sku;

    @Excel(name = "商品类型", width = 15)
    @ApiModelProperty("商品类型")
    private Integer productType;

    @Excel(name = "商品名称", width = 15)
    @ApiModelProperty("商品名称")
    private String productName;

    @ApiModelProperty("商品描述")
    private String subTitle;

    @Excel(name = "销量", width = 15)
    @ApiModelProperty("销量")
    private Long sale;

    @Excel(name = "销售额", width = 15)
    @ApiModelProperty("销售额")
    private BigDecimal saleAmount;

    @Excel(name = "销售价", width = 15)
    @ApiModelProperty("销售价")
    private BigDecimal price;

    @Excel(name = "成本价", width = 15)
    @ApiModelProperty("成本价")
    private BigDecimal costPrice;

    @Excel(name = "折扣价", width = 15)
    @ApiModelProperty("折扣价")
    private BigDecimal discountPrice;

    @Excel(name = "代理折扣价", width = 15)
    @ApiModelProperty("代理折扣价")
    @TableField(exist = false)
    private BigDecimal agentDiscountPrice;

    @Excel(name = "最高折扣价", width = 15)
    @ApiModelProperty("最高折扣价")
    private BigDecimal maxDiscountPrice;

    @Excel(name = "最小折扣价", width = 15)
    @ApiModelProperty("最小折扣价")
    private BigDecimal minDiscountPrice;

    @Excel(name = "代理商授权价")
    @ApiModelProperty("代理商授权价")
    @TableField(exist = false)
    private BigDecimal agentPrice;

    @Excel(name = "单位（数量）")
    @ApiModelProperty("单位（数量）")
    private Integer unitAmount;

    @ApiModelProperty("授权类型（0-指定代理商 1-全部授权）")
    private Integer grantType;

    @ApiModelProperty("图片")
    private String albumPics;

}
