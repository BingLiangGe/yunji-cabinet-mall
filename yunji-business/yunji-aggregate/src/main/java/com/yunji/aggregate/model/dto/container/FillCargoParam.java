package com.yunji.aggregate.model.dto.container;

import com.yunji.common.base.PageDTO;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @Project: yunji-cabinet-mall
 * @Package: com.yunji.cabinet.params
 * @Title: FillCargoParam
 * @Description: TODO:
 * <p>
 * History:
 * Date                     Version     Author          Summary
 * ============================================================
 * 2024-06-19 10:36:37      V1.0        huaaotian       新建类
 */
@Data
public class FillCargoParam extends PageDTO {

    @ApiModelProperty("维护ID")
    private Long maintainId;

    @ApiModelProperty(value = "货柜ID")
    private Long containerId;

    @ApiModelProperty(value = "货柜名称")
    private String containerName;

    @ApiModelProperty(value = "所属ID")
    private Long belongId;

    @ApiModelProperty(value = "商品ID")
    private Long productId;

    @ApiModelProperty(value = "商品名称")
    private Long productName;

    @ApiModelProperty(value = "经理用户ID")
    private Long managerId;

    @ApiModelProperty("补货状态 0-查看三天未补货")
    private Integer fillCargoStatus;

}