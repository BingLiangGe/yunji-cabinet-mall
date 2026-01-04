package com.yunji.common.model.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.yunji.common.annotation.Excel;
import com.yunji.common.base.PageDTO;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * 通知公告表 sys_notice
 *
 * @author yunji
 */
@Data
@TableName("sys_notice")
public class SysNoticeDO extends PageDTO implements Serializable {
    private static final long serialVersionUID = -1303944167813510277L;

    @ApiModelProperty("公告ID")
    @TableId(type = IdType.AUTO)
    private Long noticeId;

    @ApiModelProperty("公告标题")
    private String noticeTitle;

    @ApiModelProperty("公告类型(1:通知;2:公告;)")
    private String noticeType;

    @ApiModelProperty("公告内容")
    private String noticeContent;

    @ApiModelProperty("公告状态(0:正常;1:关闭;)")
    private String status;

    @Excel(name = "商品描述", width = 15)
    @ApiModelProperty("商品描述")
    private String subTitle;

    @Excel(name = "货柜ID", width = 15)
    @ApiModelProperty("货柜ID")
    private Long containerId;

    @Excel(name = "货柜名称", width = 15)
    @ApiModelProperty("货柜名称")
    private String containerName;

    @Excel(name = "省份名称", width = 15)
    @ApiModelProperty("省份名称")
    private String provinceName;

    @Excel(name = "省份名称", width = 15)
    @ApiModelProperty("省份代码")
    private String provinceCode;

    @ApiModelProperty("城市名称")
    @Excel(name = "城市名称", width = 15)
    private String cityName;

    @ApiModelProperty("城市代码")
    @Excel(name = "省份名称", width = 15)
    private String cityCode;

    @ApiModelProperty("区县名称")
    @Excel(name = "区县名称", width = 15)
    private String countyName;

    @ApiModelProperty("区县代码")
    @Excel(name = "区县代码", width = 15)
    private String countyCode;

    @Excel(name = "货柜地址", width = 15)
    @ApiModelProperty("货柜地址")
    private String region;

    @Excel(name = "货柜详细地址", width = 15)
    @ApiModelProperty("货柜详细地址")
    private String address;

    @Excel(name = "货柜格子序号", width = 15)
    @ApiModelProperty("货柜格子序号")
    private String ordinal;

    @Excel(name = "当前存在格子序号", width = 15)
    @ApiModelProperty("当前存在格子序号")
    private String currentOrdinal;

    @Excel(name = "货柜qrcode", width = 15)
    @ApiModelProperty("货柜qrcode")
    private String qrcode;

    @Excel(name = "空格数量", width = 15)
    @ApiModelProperty("空格数量")
    private Integer emptyCellNums;

    @Excel(name = "补货员工ID", width = 15)
    @ApiModelProperty("补货员工ID")
    private Long staffId;

    @Excel(name = "站点ID", width = 15)
    @ApiModelProperty("站点ID")
    @TableField(exist = false)
    private Long siteId;

    @Excel(name = "站点名称", width = 15)
    @ApiModelProperty("站点名称")
    @TableField(exist = false)
    private String siteName;

    /**
     * 创建人名称
     */
    @Excel(name = "创建人名称")
    @ApiModelProperty("创建人名称")
    private String createBy;

    /**
     * 创建时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "创建时间", dateFormat = "yyyy-MM-dd HH:mm:ss")
    @ApiModelProperty("创建时间")
    private Date createTime;

    /**
     * 更新人ID
     */
    @ApiModelProperty("更新人")
    private String updateBy;

    /**
     * 更新时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @ApiModelProperty("更新时间")
    private Date updateTime;

}
