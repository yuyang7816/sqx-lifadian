package com.sqx.app.shop.domain.bo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author chengming
 * @since 2025/9/12
 */
@Data
public class ShopInfoNearBo {

    @Schema(description = "经度")
    private BigDecimal lng;

    @Schema(description = "未读")
    private BigDecimal lat;
}
