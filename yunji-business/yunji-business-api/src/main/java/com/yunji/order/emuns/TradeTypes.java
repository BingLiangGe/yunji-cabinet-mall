package com.yunji.order.emuns;

import com.yunji.common.utils.bean.BeanUtils;

import java.util.Objects;

/**
 * @Project: yunji-cabinet-mall
 * @Package: com.yunji.order.emuns
 * @Title: TradeTypes
 * @Description: 交易类型
 * <p>
 * History:
 * Date                     Version     Author          Summary
 * ============================================================
 * 2024-04-10 17:31:47      V1.0        XiaoZhang       新建类
 */

public enum TradeTypes {
    PRODUCT_BUYING(11, "商品购买"),
    PURSE_RECHARGE(12, "钱包充值"),
    PURSE_PAYOUTS(13, "钱包提现"),
    PRODUCT_BUYING_REFUND(14, "商品购买退款"),
    AGENT_COSTING(21, "代理费用"),
    PROFIT_SHARING(22, "员工分成"),
    PRODUCT_PROFIT(23, "商品收益"),
    MANAGER_SHARING(27, "经理用户分成"),
    AGENT_COSTING_REFUND(24, "代理费用退款"),
    PROFIT_SHARING_REFUND(25, "员工分成退款"),
    PRODUCT_PROFIT_REFUND(26, "商品收益退款"),
    MANAGER_SHARING_REFUND(28, "经理用户分成退款");
    private final Integer code;
    private final String text;

    TradeTypes(Integer code, String text) {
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
        TradeTypes[] enums = TradeTypes.values();
        for (TradeTypes e : enums) {
            if (Objects.equals(e.code, code)) {
                return e.text;
            }
        }
        return null;
    }
}
