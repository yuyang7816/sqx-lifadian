package com.sqx.app.card.userCard.enums;

/**
 * @author chengming
 * @since 2025/7/7
 */
public enum UserCardStatus {
    PENDING_BIND(1, "待绑定"),
    BOUND(2, "已绑定"),
    PENDING_RECEIVE(3, "待领取"),
    RECEIVED(4, "已领取");
    ;

    private final Integer code;
    private final String desc;

    UserCardStatus(Integer code, String desc) {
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
