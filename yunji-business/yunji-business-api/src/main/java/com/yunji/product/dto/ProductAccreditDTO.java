package com.yunji.product.dto;

import io.swagger.annotations.ApiModelProperty;

/**
 * @Project: yunji-cabinet-mall
 * @Package: com.yunji.product.dto
 * @Title: ProductAccreditDTO
 * <p>
 * History:
 * Date                     Version     Author          Summary
 * ============================================================
 * 2024-09-06 18:25:36      V1.0        huaaotian       新建类
 */

public class ProductAccreditDTO {

    @ApiModelProperty("网点ID")
    private Long siteId;

    @ApiModelProperty("代理ID")
    private Long agentId;

    @ApiModelProperty("授权状态 0-开启 1-停用")
    private Integer status;

    @ApiModelProperty("商品Ids")
    private Long[] productIds;

    public Long getSiteId() {
        return siteId;
    }

    public void setSiteId(Long siteId) {
        this.siteId = siteId;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public Long getAgentId() {
        return agentId;
    }

    public void setAgentId(Long agentId) {
        this.agentId = agentId;
    }

    public Long[] getProductIds() {
        return productIds;
    }

    public void setProductIds(Long[] productIds) {
        this.productIds = productIds;
    }
}