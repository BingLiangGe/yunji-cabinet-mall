package com.yunji.cabinet.dto;

import io.swagger.annotations.ApiModelProperty;

import java.io.Serializable;

/**
 * @Project yunji-cabinet-mall
 * @Package com.yunji.cabinet.dto
 * @FileName BindCodeDTO.java
 * @Copyright Copyright © 2024 云集互联. All Rights Reserved
 * @Company com
 * @Version 1.0
 * @Since JDK1.8.0_201
 * @CreateTime 2024-06-08 18:13:57
 * @Description 绑定二维码和芯片信息
 * @Modification History
 * Author					History Time			Version			Description
 * -------------------------------------------------------------------------------
 * xiaozhang0803@163.com	2024-06-08 18:13:57		1.0				1.0
 */
public class BindCodeDTO implements Serializable {
    private static final long serialVersionUID = 6139050306123800937L;

    @ApiModelProperty(value = "二维码Code", required = true)
    private String randomCode;

    @ApiModelProperty(value = "芯片IMEI", required = true)
    private String chipImei;

    @ApiModelProperty(value = "芯片SN", required = true)
    private String chipSn;

    public String getRandomCode() {
        return randomCode;
    }

    public void setRandomCode(String randomCode) {
        this.randomCode = randomCode;
    }

    public String getChipImei() {
        return chipImei;
    }

    public void setChipImei(String chipImei) {
        this.chipImei = chipImei;
    }

    public String getChipSn() {
        return chipSn;
    }

    public void setChipSn(String chipSn) {
        this.chipSn = chipSn;
    }

    @Override
    public String toString() {
        return "BindCodeDTO{" + "randomCode='" + randomCode + '\'' +
                ", chipImei='" + chipImei + '\'' +
                ", chipSn='" + chipSn + '\'' + '}';
    }
}