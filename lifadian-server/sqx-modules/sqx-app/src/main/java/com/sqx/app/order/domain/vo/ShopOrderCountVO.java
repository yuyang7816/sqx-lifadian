package com.sqx.app.order.domain.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author chengming
 * @since 2026/1/26
 */
@Data
public class ShopOrderCountVO {

    @Schema(description = "状态")
    private Integer status;

    @Schema(description = "数量")
    private Integer count;

}
