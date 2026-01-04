package com.yunji.order.emuns;

import com.yunji.common.utils.bean.BeanUtils;

import java.util.Objects;

public enum CloseTypes {
    ALIVE(0, "数据存活"),
    SYSTEM(1, "系统自动关闭"),
    MANUAL(2, "人工手动关闭");
    private final Integer code;
    private final String text;

    CloseTypes(Integer code, String text) {
        this.code = code;
        this.text = text;
    }

    public Integer getCode() {
        return code;
    }

    public String getText() {
        return text;
    }

    public static String get(Integer code) {
        if (BeanUtils.isNull(code)) {
            return null;
        }
        CloseTypes[] enums = CloseTypes.values();
        for (CloseTypes e : enums) {
            if (Objects.equals(e.code, code)) {
                return e.text;
            }
        }
        return null;
    }
}
