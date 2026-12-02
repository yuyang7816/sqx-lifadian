package com.sqx.app.order.domain.bo;

import lombok.Data;
import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;

/**
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-07-07 10:09:56
 */
@Data
public class OrderSaveBo {
    @Schema(description = "预约id")
    private Long appointmentId;

    @Schema(description = "用户id")
    private Long userId;

    @Schema(description = "优惠券id")
    private Long couponId;

    @Schema(description = "金额")
    private BigDecimal amount;

    @Schema(description = "订单类型 1:预约订单")
    private Integer type;

    @Schema(description = "预约姓名")
    private String appointmentName;

    @Schema(description = "预约手机号")
    private String appointmentPhone;
}
