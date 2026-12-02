package com.sqx.app.hairdresser.domain.bo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author chengming
 * @since 2026/1/29
 */
@Data
public class HairdresserRemoveBo {

    @Schema(description = "理发师ID")
    private Long hairdresserId;
}
