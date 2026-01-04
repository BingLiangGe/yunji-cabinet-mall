package com.yunji.cabinet.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.yunji.common.annotation.Excel;
import com.yunji.common.base.BaseDelFlagDO;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.validator.constraints.Length;

import javax.validation.constraints.Max;

;import java.io.Serializable;

/**
 * @Project yunji-cabinet-mall
 * @Package com.yunji.cabinet.domain
 * @FileName CabinetShape.java
 * @Copyright Copyright © 2024 云集互联. All Rights Reserved
 * Company		com
 * @version 1.0
 * @since JDK 1.8.0_202
 * @CreateTime 2024-04-01 16:03:37
 * @Description 货柜外形信息
 * @Modification Author                    History Time			Version				Description
 * --------------------------------------------------------------------------------
 * Huaaotian				2024-04-01 16:03:37		1.0					1.0 Version
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@TableName("t_container_shape")
public class CabinetShapeDO extends BaseDelFlagDO implements Serializable {
    private static final long serialVersionUID = 9041622024156513262L;
    @ApiModelProperty("外形ID")
    @Excel(name = "外形ID", width = 15)
    @TableId(type = IdType.AUTO)
    private Long shapeId;

    @ApiModelProperty("外形名称")
    @Excel(name = "外形名称", width = 15)
    @Length(message = "货柜外形不能超过{max}个字符", max = 10)
    private String shapeName;

    @ApiModelProperty("格子数")
    @Excel(name = "格子数", width = 15)
    @Max(message = "格子数不能超过{value}", value = 99)
    private Integer nums;
}
