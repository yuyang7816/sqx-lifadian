package com.sqx.app.order.domain.bo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotNull;
import java.math.BigDecimal;

/**
 * @author chengming
 * @since 2025/9/15
 */
@Data
public class OrderRefundBo {

    @Schema(description = "订单id")
    @NotNull(message = "订单id不能为空")
    private Long orderId;

    @Schema(description = "退款金额, 可选")
    private BigDecimal amount;
}
