package com.sqx.app.hairdresser.domain.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author chengming
 * @since 2026/2/2
 */
@Data
public class BusyHourBO {

    @Schema(description = "理发师id")
    private Long hairdresserId;
}
