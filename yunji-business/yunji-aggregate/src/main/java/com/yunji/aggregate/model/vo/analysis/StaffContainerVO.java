package com.yunji.aggregate.model.vo.analysis;

import com.yunji.common.annotation.Excel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @Project: yunji-cabinet-mall
 * @Package: com.yunji.staff.entity.vo
 * @Title: StaffContainerData
 * @Description: :
 * <p>
 * History:
 * Date                     Version     Author          Summary
 * ============================================================
 * 2024-04-17 17:17:52      V1.0        huaaotian       新建类
 */
@Data
public class StaffContainerVO {

    @ApiModelProperty("总货柜数量(个)")
    @Excel(name = "总货柜数量(个)", width = 15)
    private Integer totalCount;

    @ApiModelProperty("使用中(已激活)(个)")
    @Excel(name = "使用中(已激活)(个)", width = 15)
    private Integer usingCount;

    @ApiModelProperty("未使用(未激活)(个)")
    @Excel(name = "未使用(未激活)(个)", width = 15)
    private Integer unUsingCount;

    @ApiModelProperty("货柜近7天交易笔数")
    @Excel(name = "货柜近7天交易")
    private Integer sevenCount;

    @ApiModelProperty("货柜近15天交易笔数")
    @Excel(name = "货柜近15天交易笔数", width = 15)
    private Integer fifteenCount;

    @ApiModelProperty("货柜近30天交易笔数")
    @Excel(name = "货柜近30天交易笔数", width = 15)
    private Integer thirtyCount;

    @ApiModelProperty("货柜近60天交易笔数")
    @Excel(name = "货柜近60天交易笔数", width = 15)
    private Integer sixtyCount;

    @ApiModelProperty("货柜近180天交易笔数")
    @Excel(name = "货柜近180天交易笔数", width = 15)
    private Integer oneEightCount;
}