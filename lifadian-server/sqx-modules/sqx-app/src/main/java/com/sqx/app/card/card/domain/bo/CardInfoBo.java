package com.sqx.app.card.card.domain.bo;

import lombok.Data;
import io.swagger.v3.oas.annotations.media.Schema;

import javax.validation.constraints.NotNull;

/**
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-07-07 14:03:51
 */
@Data
public class CardInfoBo {
    @NotNull(message = "id不能为空")
    private Long id;

}
