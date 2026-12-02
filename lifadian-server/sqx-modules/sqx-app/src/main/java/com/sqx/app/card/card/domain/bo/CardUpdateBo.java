package com.sqx.app.card.card.domain.bo;

import com.sqx.app.card.cardValue.domain.entity.CardValue;
import lombok.Data;
import io.swagger.v3.oas.annotations.media.Schema;

import javax.validation.constraints.NotNull;
import java.util.List;

/**
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-07-07 14:03:51
 */
@Data
public class CardUpdateBo {

    @Schema(description = "id")
    @NotNull(message = "id不能为空")
    private Long id;

    @Schema(description = "名称")
    private String name;

    @Schema(description = "封面图")
    private String img;

    @Schema(description = "规格列表")
    private List<CardValue> cardValueList;
}
