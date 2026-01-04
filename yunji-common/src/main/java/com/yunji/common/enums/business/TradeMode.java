package com.yunji.common.enums.business;

import com.yunji.common.utils.bean.BeanUtils;

import java.util.Objects;

/**
 * @Project: yunji-cabinet-mall
 * @Package: com.yunji.order.emuns
 * @Title: TradeMode
 *
 * History:
 * Date                     Version     Author          Summary
 * ============================================================
 * 2024-10-26 17:50:17      V1.0        huaaotian       新建类
 */

public enum  TradeMode {
    ORDER(0, "订单"),
    PAYOUT(1, "提现"),
    REFUND(2, "退款");
    private final Integer code;
    private final String text;

    TradeMode(Integer code, String text)
    {
        this.code = code;
        this.text = text;
    }

    public Integer getCode()
    {
        return code;
    }

    public String getText()
    {
        return text;
    }

    public static String get(Integer code)
    {
        if (BeanUtils.isNull(code)) { return null; }
        TradeMode[] enums = TradeMode.values();
        for (TradeMode e: enums )
        {
            if (Objects.equals(e.code, code)) { return e.text; }
        }
        return null;
    }
}