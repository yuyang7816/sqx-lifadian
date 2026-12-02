package com.sqx.app.card.userCard.domain.bo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author chengming
 * @since 2025/7/7
 */
@Data
public class UserCardGiveBo {

    @Schema(hidden = true)
    private Long userId;

    @Schema(description = "用户u礼卡id")
    private Long id;

    @Schema(description = "目标用户手机号")
    private String targetId;
}
