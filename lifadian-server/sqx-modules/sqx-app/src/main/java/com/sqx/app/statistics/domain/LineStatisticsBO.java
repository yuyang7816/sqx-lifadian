package com.sqx.app.statistics.domain;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDate;

/**
 * @author chengming
 * @since 2026/3/16
 */
@Data
public class LineStatisticsBO {

    @Schema(description = "起始时间")
    private LocalDate startTime;

    @Schema(description = "截止时间")
    private LocalDate endTime;
}
