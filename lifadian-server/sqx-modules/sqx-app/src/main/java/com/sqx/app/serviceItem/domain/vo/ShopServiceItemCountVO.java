package com.sqx.app.serviceItem.domain.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author chengming
 * @since 2026/1/26
 */
@Data
public class ShopServiceItemCountVO {

    @Schema(description = "状态 1=上架 2=下架")
    private Integer status;

    @Schema(description = "数量")
    private Integer count;
}
