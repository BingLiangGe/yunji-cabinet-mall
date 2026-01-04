package com.yunji.aggregate.model.vo.analysis;

import com.yunji.common.annotation.Excel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @Project: yunji-cabinet-mall
 * @Package: com.yunji.cabinet.vo
 * @Title: FillCargoDataVO
 * @Description: TODO:
 * <p>
 * History:
 * Date                     Version     Author          Summary
 * ============================================================
 * 2024-06-19 14:47:17      V1.0        huaaotian       新建类
 */
@Data
public class FillCargoDataVO {

    @ApiModelProperty("待补货货柜数量")
    @Excel(name = "待补货货柜数量", width = 15)
    private Integer containerNums;

    @ApiModelProperty("待补货商品数量")
    @Excel(name = "待补货商品数量", width = 15)
    private Integer productNums;

    @ApiModelProperty("今日已补货次数")
    @Excel(name = "今日已补货次数", width = 15)
    private Integer todayFillCargoNums;

    @ApiModelProperty("总共已补货次数")
    @Excel(name = "总共已补货次数", width = 15)
    private Integer totalFillCargoNums;

    @ApiModelProperty("超三日未补货货柜数量")
    private Integer threeContainerNums;

    @ApiModelProperty("超三日未补货商品数量")
    private Integer threeProductNums;

}