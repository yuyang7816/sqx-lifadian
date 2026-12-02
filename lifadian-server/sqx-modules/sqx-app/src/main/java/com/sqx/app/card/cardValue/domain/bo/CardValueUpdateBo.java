package com.sqx.app.card.cardValue.domain.bo;

import lombok.Data;
import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;

/**
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-07-07 14:06:17
 */
@Data
public class CardValueUpdateBo {

    @Schema(description = "id")
    private Long id;

    @Schema(description = "u礼卡id")
    private Long cardId;

    @Schema(description = "价格")
    private BigDecimal price;

    @Schema(description = "面值")
    private BigDecimal faceValue;
}
