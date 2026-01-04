package com.yunji.aggregate.model.dto.container;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.yunji.common.annotation.Excel;
import com.yunji.common.base.PageDTO;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
 * @Project: yunji-cabinet-mall
 * @Package: com.yunji.cabinet.vo
 * @Title: ContainerParam
 * <p>
 * History:
 * Date                     Version     Author          Summary
 * ============================================================
 * 2024-04-23 15:45:07      V1.0        huaaotian       新建类
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class CabinetParam extends PageDTO implements Serializable {
    private static final long serialVersionUID = 7316659384462427665L;

    private Long containerId;
    private Long managerId;
    private Long belongId;
    private String qrCode;
    private String chipSn;
    private String chipImei;
    private Integer onlineStatus;
    private Integer useStatus;
    private Long shapeId;
    private Long typeId;
    private Long staffId;
    private Long agentId;
    private Long siteId;
    private Long templateId;
    private Date bindTime;
    private String containerName;
    private String siteName;
    private String agentName;

    @ApiModelProperty("父所属ID")
    private Long parentId;

    @ApiModelProperty("用户类型")
    private String userType;

    @ApiModelProperty("低的销售笔数")
    @Excel(name = "低的销售笔数", width = 15)
    private Integer minTotalCount;

    @ApiModelProperty("高的销售笔数")
    @Excel(name = "高的销售笔数", width = 15)
    private Integer maxTotalCount;

    @ApiModelProperty("低的销售金额")
    @Excel(name = "低的销售金额", width = 15)
    private BigDecimal minTotalAmount;

    @ApiModelProperty("高的销售金额")
    @Excel(name = "高的销售金额", width = 15)
    private BigDecimal maxTotalAmount;

    @ApiModelProperty("低的创建时间")
    @Excel(name = "低的创建时间", width = 15)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date startCreateTime;

    @ApiModelProperty("高的创建时间")
    @Excel(name = "高的创建时间", width = 15)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date closeCreateTime;

    @ApiModelProperty("三合一查询编码")
    @Excel(name = "三合一查询编码", width = 15)
    private String code;

    @ApiModelProperty("搜索字段")
    private String searchFiled;

    @ApiModelProperty("0 无货 1 不缺货 2 缺货")
    private Integer cellStatus;

    @ApiModelProperty("天数时长(传分钟)")
    private Integer cycleMinutes;

    @ApiModelProperty("绑定查询")
    private Integer bindSearch;

}