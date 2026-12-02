package com.sqx.app.shop.domain.bo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotNull;

/**
 * @author chengming
 * @since 2026/2/28
 */
@Data
public class ShopInfoUpdateStatusBo {

    @Schema(description = "店铺ID")
    @NotNull(message = "店铺ID不能为空")
    private Long shopId;

    @Schema(description = "用户ID")
    private Long userId;

    @Schema(description = "状态 0=未营业 1=营业中")
    private Integer status;
}
