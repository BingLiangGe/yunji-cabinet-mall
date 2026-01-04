package com.yunji.cabinet.dto;

import com.yunji.cabinet.domain.CabinetCell;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


import javax.validation.constraints.NotNull;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CabinetChangeDTO {

    @NotNull(message = "请选择新网点")
    @ApiModelProperty("新网点ID")
    private Long newSiteId;
    @ApiModelProperty("网点ID")
    private Long siteId;
    @ApiModelProperty("外形ID")
    private Long shapeId;
    @NotNull(message = "请选择货柜")
    @ApiModelProperty("货柜Ids")
    private List<Long> containerIds;
    @NotNull
    @ApiModelProperty("模板ID")
    private Long templateId;
    @NotNull(message = "格子信息不能为null")
    @ApiModelProperty("格子信息")
    private List<CabinetCell> cells;

}
