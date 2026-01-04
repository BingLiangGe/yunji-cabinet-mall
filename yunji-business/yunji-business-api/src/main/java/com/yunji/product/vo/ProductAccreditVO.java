package com.yunji.product.vo;

import io.swagger.annotations.ApiModelProperty;

/**
 * @Project: yunji-cabinet-mall
 * @Package: com.yunji.product.vo
 * @Title: ProductAccreditVO
 * <p>
 * History:
 * Date                     Version     Author          Summary
 * ============================================================
 * 2024-09-06 18:17:52      V1.0        huaaotian       新建类
 */

public class ProductAccreditVO {

    @ApiModelProperty("商品ID")
    private Long productId;

    @ApiModelProperty("授权 0-开启 1-停用")
    private Integer accreditStatus;

    @ApiModelProperty("网点ID")
    private Long siteId;

    public Long getProductId() {
        return productId;
    }

    public void setProductId(Long productId) {
        this.productId = productId;
    }

    public Integer getAccreditStatus() {
        return accreditStatus;
    }

    public void setAccreditStatus(Integer accreditStatus) {
        this.accreditStatus = accreditStatus;
    }

    public Long getSiteId() {
        return siteId;
    }

    public void setSiteId(Long siteId) {
        this.siteId = siteId;
    }
}