package com.yunji.common.enums.common;

import com.yunji.common.utils.bean.BeanUtils;
import lombok.Getter;

@Getter
public enum RoleTypes {
    PLATE("00", "平台"),
    AGENT("11", "代理商"),
    STAFF("12", "员工"),
    SITE("13", "网点"),
    USER("21", "客户");
    private final String code;
    private final String text;

    RoleTypes(String code, String text) {
        this.code = code;
        this.text = text;
    }

    public static String get(String code) {
        if (BeanUtils.isNull(code)) {
            return null;
        }
        RoleTypes[] enums = RoleTypes.values();
        for (RoleTypes e : enums) {
            if (e.code.equals(code)) {
                return e.text;
            }
        }
        return null;
    }
}
