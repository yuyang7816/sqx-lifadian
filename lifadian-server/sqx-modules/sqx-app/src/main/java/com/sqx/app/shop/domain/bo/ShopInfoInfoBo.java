package com.sqx.app.shop.domain.bo;

import lombok.Data;
import io.swagger.v3.oas.annotations.media.Schema;

import javax.validation.constraints.NotNull;

/**
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-06-26 14:27:01
 */
@Data
public class ShopInfoInfoBo {

    @Schema(description = "id")
    @NotNull(message = "id不能为空")
    private Long shopId;

}
