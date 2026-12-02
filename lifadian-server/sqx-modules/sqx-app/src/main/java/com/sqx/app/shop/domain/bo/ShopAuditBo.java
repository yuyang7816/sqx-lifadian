package com.sqx.app.shop.domain.bo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotNull;

/**
 * @author chengming
 * @since 2025/9/15
 */
@Data
public class ShopAuditBo {

    @Schema(description = "店铺id")
    @NotNull(message = "店铺id不能为空")
    private Long shopId;

    @Schema(description = "是否营业中  0未营业 1营业中 2待审核 3:审核拒绝")
    private Integer status;

    @Schema(description = "审核理由")
    private String reason;
}
