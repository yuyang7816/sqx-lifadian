package com.sqx.app.transaction.enums;

/**
 * @author chengming
 * @since 2026/1/26
 */
public enum TransactionDirection {

    INCR,
    DECR;

    TransactionDirection() {
    }

    public String getValue() {
        return name().toLowerCase();
    }
}
