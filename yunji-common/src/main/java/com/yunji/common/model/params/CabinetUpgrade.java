package com.yunji.common.model.params;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.Date;

/**
 * @version 1.0
 * @Project yunji-cabinet-mall
 * @Package com.yunji.netty.domain
 * @FileName CabinetUpgrade.java
 * @Copyright Copyright © 2024 云集互联. All Rights Reserved
 * Company		com
 * @CreateTime 2024-08-08 17:58:35
 * @Description 货柜升级对象
 * @Modification Author                    History Time			Version				Description
 * --------------------------------------------------------------------------------
 * xiaozhang0803@163.com	2024-08-08 17:58:35		1.0					1.0 Version
 * @since JDK 1.8.0_202
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CabinetUpgrade implements Serializable {
    private static final long serialVersionUID = 394765853316007694L;

    //@ApiModelProperty("芯片代码")
    private String chip;

    //@ApiModelProperty("文件地址")
    private Long fileId;

    //@ApiModelProperty("文件版本")
    private String version;

    // 任务详情ID
    private Long infoId;

    //@ApiModelProperty("分包大小")
    private Integer packet;

    //@ApiModelProperty("升级进度")
    private Integer progress;

    //@ApiModelProperty("启动时间")
    private Date bootTime;

    //@ApiModelProperty("消耗时间")
    private Long costTime;

}