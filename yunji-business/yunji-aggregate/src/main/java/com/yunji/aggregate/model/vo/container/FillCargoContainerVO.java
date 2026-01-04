package com.yunji.aggregate.model.vo.container;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.yunji.common.annotation.Excel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;
import java.util.List;

/**
 * @Project: yunji-cabinet-mall
 * @Package: com.yunji.cabinet.vo
 * @Title: FillCargoContainerVO
 * @Description: TODO:
 * <p>
 * History:
 * Date                     Version     Author          Summary
 * ============================================================
 * 2024-06-19 10:45:36      V1.0        huaaotian       补货货柜列表
 */
@Data
public class FillCargoContainerVO {

    @ApiModelProperty("货柜ID")
    @Excel(name = "货柜ID", width = 15)
    private Long containerId;

    @ApiModelProperty("货柜名称")
    @Excel(name = "货柜名称", width = 15)
    private String containerName;

    @ApiModelProperty("货柜格子信息")
    @Excel(name = "货柜格子信息", width = 15)
    private List<CabinetCellVO> cells;

    @ApiModelProperty("数量")
    @Excel(name = "数量", width = 15)
    private Integer nums;

    @ApiModelProperty("已售时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date offlineTime;

}