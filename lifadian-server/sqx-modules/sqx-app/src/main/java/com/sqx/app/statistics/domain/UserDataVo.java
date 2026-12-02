package com.sqx.app.statistics.domain;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author chengming
 * @since 2025/9/12
 */
@Data
public class UserDataVo {

    @Schema(description = "余额")
    private BigDecimal amount;

    @Schema(description = "优惠券数量")
    private Long couponCount;

    @Schema(description = "u礼卡数量")
    private Long cardCount;
}
