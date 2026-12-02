package com.sqx.app.order.enums;

/**
 * @author chengming
 * @since 2025/7/7
 */
public enum OrderType {
    APPOINTMENT(1, "预约订单");

    private final Integer code;
    private final String desc;

    OrderType(Integer code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    public Integer getCode() {
        return code;
    }

    public String getDesc() {
        return desc;
    }
}
