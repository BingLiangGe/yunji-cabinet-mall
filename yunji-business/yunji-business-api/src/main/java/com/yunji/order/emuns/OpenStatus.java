package com.yunji.order.emuns;

import com.yunji.common.utils.bean.BeanUtils;

import java.util.Objects;

public enum OpenStatus {
    CLOSED(0, "未开柜"),
    OPENED(1, "已开柜");
    private final Integer code;
    private final String text;

    OpenStatus(Integer code, String text) {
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
        OpenStatus[] enums = OpenStatus.values();
        for (OpenStatus e : enums) {
            if (Objects.equals(e.code, code)) {
                return e.text;
            }
        }
        return null;
    }
}
