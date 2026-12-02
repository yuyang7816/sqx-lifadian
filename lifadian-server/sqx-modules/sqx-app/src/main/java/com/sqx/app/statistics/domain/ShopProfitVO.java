package com.sqx.app.statistics.domain;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author chengming
 * @since 2026/1/26
 */
@Data
public class ShopProfitVO {

    @Schema(description = "总收益")
    private BigDecimal totalProfit;

    @Schema(description = "月收益")
    private BigDecimal monthProfit;

    @Schema(description = "今日收益")
    private BigDecimal dayProfit;
}
