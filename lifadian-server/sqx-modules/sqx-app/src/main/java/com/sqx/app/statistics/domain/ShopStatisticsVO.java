package com.sqx.app.statistics.domain;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author chengming
 * @since 2026/3/16
 */
@Data
public class ShopStatisticsVO {

    @Schema(description = "店铺名")
    private String shopName;

    @Schema(description = "店铺地址")
    private String shopAddress;

    @Schema(description = "收益")
    private BigDecimal balance;
}
