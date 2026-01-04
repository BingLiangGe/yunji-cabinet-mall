package com.yunji.cabinet.dto;

import com.yunji.cabinet.domain.CabinetCell;
import io.swagger.annotations.ApiModelProperty;

import java.util.List;

/**
 * @Project: yunji-cabinet-mall
 * @Package: com.yunji.cabinet.dto
 * @Title: SetProductDTO
 * <p>
 * History:
 * Date                     Version     Author          Summary
 * ============================================================
 * 2024-09-07 10:32:15      V1.0        huaaotian       新建类
 */

public class SetProductDTO {

    @ApiModelProperty("站点ID")
    private Long siteId;

    @ApiModelProperty("货柜Ids")
    private Long[] containerIds;

    @ApiModelProperty("模板ID")
    private Long templateId;

    @ApiModelProperty("货柜格子信息")
    private List<CabinetCell> cells;

    public Long getSiteId() {
        return siteId;
    }

    public void setSiteId(Long siteId) {
        this.siteId = siteId;
    }

    public Long[] getContainerIds() {
        return containerIds;
    }

    public void setContainerIds(Long[] containerIds) {
        this.containerIds = containerIds;
    }

    public Long getTemplateId() {
        return templateId;
    }

    public void setTemplateId(Long templateId) {
        this.templateId = templateId;
    }

    public List<CabinetCell> getCells() {
        return cells;
    }

    public void setCells(List<CabinetCell> cells) {
        this.cells = cells;
    }
}