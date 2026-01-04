package com.yunji.cabinet.params;

import com.yunji.common.base.PageDTO;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @Project: yunji-cabinet-mall
 * @Package: com.yunji.cabinet.params
 * @Title: MaintainParam
 * <p>
 * History:
 * Date                     Version     Author          Summary
 * ============================================================
 * 2024-11-02 09:58:38      V1.0        huaaotian       新建类
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class MaintainParam extends PageDTO {

    @ApiModelProperty("货柜ID")
    private Long containerId;

    @ApiModelProperty("维护类型 0-补货")
    private Integer maintainType;

}