package com.sqx.app.statistics.domain;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author chengming
 * @since 2026/3/17
 */
@Data
public class CouponStatisticsVO {

    @Schema(description = "已领取优惠券数")
    private Long totalCount;

    @Schema(description = "已使用优惠券数")
    private Long usedCount;

    @Schema(description = "失效优惠券数")
    private Long expireCount;

    @Schema(description = "已领取优惠券金额")
    private BigDecimal totalAmount;

    @Schema(description = "已使用优惠券金额")
    private BigDecimal usedAmount;

    @Schema(description = "失效优惠券金额")
    private BigDecimal expireAmount;
}
