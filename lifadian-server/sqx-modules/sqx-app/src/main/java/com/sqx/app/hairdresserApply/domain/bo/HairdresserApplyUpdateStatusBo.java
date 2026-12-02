package com.sqx.app.hairdresserApply.domain.bo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author chengming
 * @since 2025/9/15
 */
@Data
public class HairdresserApplyUpdateStatusBo {

    @Schema(description = "申请id")
    private Long id;

    @Schema(description = "状态 1=待处理 2=已处理")
    private Integer status;
}
