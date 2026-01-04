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

;import java.io.Serializable;

/**
 * @Project yunji-cabinet-mall
 * @Package com.yunji.cabinet.domain
 * @FileName BindCode.java
 * @Copyright Copyright © 2024 云集互联. All Rights Reserved
 * Company		com
 * @version 1.0
 * @since JDK 1.8.0_202
 * @CreateTime 2024-03-30 16:03:37
 * @Description 二维码芯片绑定信息
 * @Modification Author                    History Time			Version				Description
 * --------------------------------------------------------------------------------
 * Huaaotian				2024-03-30 16:03:37		1.0					1.0 Version
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@TableName("t_bind_code")
public class BindCodeDO extends BaseDelFlagDO implements Serializable {
    private static final long serialVersionUID = -340735726599341941L;

    @ApiModelProperty("主键ID")
    @Excel(name = "主键ID")
    @TableId(type = IdType.AUTO)
    private Integer id;

    @ApiModelProperty("芯片SN")
    @Excel(name = "芯片SN")
    private String chipSn;

    @ApiModelProperty("随机二维码编码")
    @Excel(name = "随机二维码编码")
    private String randomCode;

    @ApiModelProperty("绑定状态 (0-未绑定 1-已绑定")
    @Excel(name = "绑定状态 (0-未绑定 1-已绑定)")
    private Integer status;

}
