package com.sqx.app.serviceItem.enums;

/**
 * @author chengming
 * @since 2026/1/27
 */
public enum ServiceItemStatus {

    ENABLED(1),
    DISABLED(2)
    ;

    private final Integer value;

    ServiceItemStatus(Integer value) {
        this.value = value;
    }

    public Integer getValue() {
        return value;
    }
}
