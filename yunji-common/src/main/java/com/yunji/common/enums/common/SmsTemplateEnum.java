package com.yunji.common.enums.common;

import com.yunji.common.utils.bean.BeanUtils;
import lombok.Getter;

import java.util.Objects;

@Getter
public enum SmsTemplateEnum {
    LOGIN(1,"SMS_489860283","code"),
    OUT_STOCK(2,"SMS_489765257","nums");

    private final Integer templateType;
    private final String templateCode;
    private final String templateParam;

    SmsTemplateEnum(Integer templateType, String templateCode, String templateParam) {
        this.templateType = templateType;
        this.templateCode = templateCode;
        this.templateParam = templateParam;
    }

    public static SmsTemplateEnum getSmsTemplateEnum(Integer templateType) {
        if (BeanUtils.isNull(templateType)){
            return null;
        }
        SmsTemplateEnum[] values = SmsTemplateEnum.values();
        for (SmsTemplateEnum e : values) {
            if (Objects.equals(e.templateType,templateType)){
                return e;
            }
        }
        return null;
    }

    public static String getTemplateCode(Integer templateType) {
        return Objects.requireNonNull(getSmsTemplateEnum(templateType)).getTemplateCode();
    }

    public static  String getTemplateParam(Integer templateType) {
        return Objects.requireNonNull(getSmsTemplateEnum(templateType)).getTemplateParam();
    }
}
