package com.sqx.app.card.card.domain.vo;

import com.sqx.app.card.card.domain.entity.Card;
import com.sqx.app.card.cardValue.domain.entity.CardValue;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.List;

/**
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-07-07 14:03:51
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class CardVo extends Card{

    @Schema(description = "u礼卡规格列表")
    private List<CardValue> cardValueList;
}
