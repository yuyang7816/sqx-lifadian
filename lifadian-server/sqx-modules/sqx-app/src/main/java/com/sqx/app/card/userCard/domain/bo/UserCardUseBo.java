package com.sqx.app.card.userCard.domain.bo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author chengming
 * @since 2025/9/10
 */
@Data
public class UserCardUseBo {

    @Schema(description = "用户id", hidden = true)
    private Long userId;

    @Schema(description = "用户u礼卡id")
    private Long id;

    @Schema(description = "金额")
    private BigDecimal amount;
}
