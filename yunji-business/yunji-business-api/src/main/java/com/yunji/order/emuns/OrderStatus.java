package com.yunji.order.emuns;

import com.yunji.common.utils.bean.BeanUtils;

import java.util.Objects;

/**
 * @Project: yunji-cabinet-mall
 * @Package: com.yunji.order.emuns
 * @Title: OrderStatus
 * @Description: 订单状态
 * <p>
 * History:
 * Date                     Version     Author          Summary
 * ============================================================
 * 2024-04-10 15:26:19      V1.0        XiaoZhang       新建类
 */

public enum OrderStatus {
    WAIT_PAYING(0, "待支付"),
    PAY_SUCCESS(1, "支付成功"),
    ORDER_FINISH(2, "已完成"),
    APPLY_REFUND(3, "申请退款"),
    ORDER_REFUND(4, "退款中"),
    REFUND_FINISH(5, "已退款"),
    PAY_FAILURE(6, "支付失败"),
    ORDER_CLOSED(7, "已关闭");

    private final Integer code;
    private final String text;

    OrderStatus(Integer code, String text) {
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
        OrderStatus[] enums = OrderStatus.values();
        for (OrderStatus e : enums) {
            if (Objects.equals(e.code, code)) {
                return e.text;
            }
        }
        return null;
    }

    public static OrderStatus getEnum(Integer code) {
        if (BeanUtils.isNull(code)) {
            return null;
        }
        OrderStatus[] enums = OrderStatus.values();
        for (OrderStatus e : enums) {
            if (Objects.equals(e.code, code)) {
                return e;
            }
        }
        return null;
    }
}
