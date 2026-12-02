package com.sqx.app.card.userCard.domain.bo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author chengming
 * @since 2025/9/8
 */
@Data
public class UserCardBindBo {

    @Schema(description = "用户id", hidden = true)
    private Long userId;

    @Schema(description = "u礼卡id")
    private Long cardId;
}
