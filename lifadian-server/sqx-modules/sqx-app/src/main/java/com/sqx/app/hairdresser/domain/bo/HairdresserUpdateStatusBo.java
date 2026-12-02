package com.sqx.app.hairdresser.domain.bo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author chengming
 * @since 2026/1/29
 */
@Data
public class HairdresserUpdateStatusBo {

    @Schema(description = "理发师ID")
    private Long hairdresserId;

    @Schema(description = "状态")
    private Integer status;
}
