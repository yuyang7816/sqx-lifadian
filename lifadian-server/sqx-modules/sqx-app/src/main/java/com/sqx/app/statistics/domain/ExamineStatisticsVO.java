package com.sqx.app.statistics.domain;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author chengming
 * @since 2026/3/16
 */
@Data
public class ExamineStatisticsVO {

    @Schema(description = "店铺待审核")
    private Long shopNum;

    @Schema(description = "理发师待审核")
    private Long hairdresserNum;
}
