package com.yunji.order.emuns;

import com.yunji.common.utils.bean.BeanUtils;

import java.util.Objects;

/**
 * @Project: yunji-cabinet-mall
 * @Package: com.yunji.order.emuns
 * @Title: PayMode
 * @Description: 支付方式
 * <p>
 * History:
 * Date                     Version     Author          Summary
 * ============================================================
 * 2024-04-10 20:03:06      V1.0        XiaoZhang       新建类
 */

public enum PayMode {
    SYSTEM(-1, "平台支付"),
    PURSE(0, "钱包支付"),
    WECHAT(1, "微信支付"),
    ALIPAY(2, "阿里支付");
    private final Integer code;
    private final String text;

    PayMode(Integer code, String text) {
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
        PayMode[] enums = PayMode.values();
        for (PayMode e : enums) {
            if (Objects.equals(e.code, code)) {
                return e.text;
            }
        }
        return null;
    }
}
