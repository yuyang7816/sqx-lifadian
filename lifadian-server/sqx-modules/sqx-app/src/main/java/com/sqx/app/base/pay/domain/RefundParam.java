package com.sqx.app.base.pay.domain;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author chengming
 * @since 2025/9/15
 */
@Data
public class RefundParam {

    @Schema(description = "订单号")
    private Long orderNo;

    @Schema(description = "退款金额")
    private BigDecimal amount;
}
