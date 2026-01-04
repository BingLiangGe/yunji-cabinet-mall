package com.yunji.cabinet.dto;

import io.swagger.annotations.ApiModelProperty;

import java.io.Serializable;

/**
 * @Project yunji-cabinet-mall
 * @Package com.yunji.cabinet.dto
 * @FileName CabinetDTO.java
 * @Copyright Copyright © 2024 云集互联. All Rights Reserved
 * Company		com
 * @version 1.0
 * @since JDK 1.8.0_202
 * @CreateTime 2024-06-07 18:08:47
 * @Description
 * @Modification Author                    History Time			Version				Description
 * --------------------------------------------------------------------------------
 * xiaozhang0803@163.com	2024-06-07 18:08:47		1.0					1.0 Version
 */
public class CabinetBindDTO implements Serializable {
    private static final long serialVersionUID = -2257434018213274190L;

    @ApiModelProperty("二维码Code")
    private String randomCode;

    @ApiModelProperty("芯片IMEI")
    private String chipImei;

    @ApiModelProperty("芯片SN")
    private String chipSn;

    @ApiModelProperty("货柜外形ID")
    private Long shapeId;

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

    public Long getShapeId() {
        return shapeId;
    }

    public void setShapeId(Long shapeId) {
        this.shapeId = shapeId;
    }

    @Override
    public String toString() {
        return "CabinetDTO{" + "randomCode='" + randomCode + '\'' + ", chipImei='" + chipImei + '\'' + ", chipSn='" + chipSn + '\'' + ", shapeId=" + shapeId + '}';
    }
}