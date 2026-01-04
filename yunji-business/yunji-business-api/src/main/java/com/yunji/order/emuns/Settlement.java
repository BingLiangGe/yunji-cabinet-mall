package com.yunji.order.emuns;

import com.yunji.common.utils.bean.BeanUtils;

import java.util.Objects;

/**
 * @Project yunji-cabinet-mall
 * @Package com.yunji.order.emuns
 * @FileName Settlement.java
 * @Copyright Copyright © 2024 云集互联. All Rights Reserved
 * Company		com
 * @version 1.0
 * @since JDK 1.8.0_202
 * @CreateTime 2024-05-11 16:57:34
 * @Description 清算状态
 * @Modification Author                    History Time			Version				Description
 * --------------------------------------------------------------------------------
 * xiaozhang0803@163.com	2024-05-11 16:57:34		1.0					1.0 Version
 */
public enum Settlement {
    UNFINISHED(0, "未清算"),
    EXECUTING(1, "清算中"),
    COMPLETED(9, "已清算");

    private final Integer code;
    private final String text;

    Settlement(Integer code, String text) {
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
        Settlement[] enums = Settlement.values();
        for (Settlement e : enums) {
            if (Objects.equals(e.code, code)) {
                return e.text;
            }
        }
        return null;
    }
}