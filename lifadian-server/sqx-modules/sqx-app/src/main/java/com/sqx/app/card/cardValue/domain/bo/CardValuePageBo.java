package com.sqx.app.card.cardValue.domain.bo;

import com.sqx.common.mybatis.domain.PageParam ;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-07-07 14:06:17
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class CardValuePageBo extends PageParam {

    @Schema(description = "卡片ID")
    private Long cardId;
}
