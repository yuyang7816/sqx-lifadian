package com.sqx.app.serviceItem.domain.bo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author chengming
 * @since 2026/1/27
 */
@Data
public class ServiceItemUpdateStatusBo {

    @Schema(description = "ID")
    private Long id;

    @Schema(description = "状态 1=上架 2=下架")
    private Integer status;
}
