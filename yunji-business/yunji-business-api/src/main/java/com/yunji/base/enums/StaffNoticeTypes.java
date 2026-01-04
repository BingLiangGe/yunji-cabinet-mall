package com.yunji.base.enums;

/**
 * @Project: yunji-cabinet-mall
 * @Package: com.yunji.user.enums
 * @Title: StaffNoticeTypes
 * @Description: : 消息类型
 * <p>
 * History:
 * Date                     Version     Author          Summary
 * ============================================================
 * 2024-04-16 15:00:42      V1.0        huaaotian       新建类
 */

public enum StaffNoticeTypes {

    CAPTURE(0, "补货"),
    SELL(1, "售卖"),
    CHANGE(2, "改价"),
    WARM(3, "预警"),
    SUGGEST(4, "建议"),
    CAPTURE_WARM(5, "补货提醒");

    private Integer code;
    private String text;

    StaffNoticeTypes(Integer code, String text) {
        this.code = code;
        this.text = text;
    }

    public Integer getCode() {
        return code;
    }


    public String getText() {
        return text;
    }

}