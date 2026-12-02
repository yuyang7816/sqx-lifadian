package com.sqx.app.order.enums;

/**
 * @author chengming
 * @since 2025/7/7
 */
public enum OrderStatus {
    UNPAID(0, "未支付"),
    PAID(1, "已支付"),
    COMPLETED(2, "已完成"),
    CANCELED(3, "已取消"),
    REFUNDING(4, "退款中"),
    REFUNDED(5, "已退款"),
    ;

    private final Integer code;
    private final String desc;

    OrderStatus(Integer code, String desc) {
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
