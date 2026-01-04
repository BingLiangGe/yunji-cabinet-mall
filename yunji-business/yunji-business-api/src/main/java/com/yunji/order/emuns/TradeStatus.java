package com.yunji.order.emuns;

import com.yunji.common.utils.bean.BeanUtils;

import java.util.Objects;

/**
 * @Project: yunji-cabinet-mall
 * @Package: com.yunji.order.emuns
 * @Title: PayStatus
 * @Description: 支付状态
 * <p>
 * History:
 * Date                     Version     Author          Summary
 * ============================================================
 * 2024-04-10 15:26:09      V1.0        XiaoZhang       新建类
 */

public enum TradeStatus {
    APPLYING(1, "待支付"),
    DEPOSIT(2, "已入账"),
    REJECTED(3, "已驳回"),

    SUCCESS(4, "支付成功"),
    FAILURE(5, "支付失败"),
    CLOSED(6, "支付关闭");
    private final Integer code;
    private final String text;

    TradeStatus(Integer code, String text) {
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
        TradeStatus[] enums = TradeStatus.values();
        for (TradeStatus e : enums) {
            if (Objects.equals(e.code, code)) {
                return e.text;
            }
        }
        return null;
    }
}
