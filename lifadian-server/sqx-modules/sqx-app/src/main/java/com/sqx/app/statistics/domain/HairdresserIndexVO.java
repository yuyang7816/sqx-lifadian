package com.sqx.app.statistics.domain;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author chengming
 * @since 2026/1/26
 */
@Data
public class HairdresserIndexVO {

    @Schema(description = "今日服务量")
    private Long dayServiceNum;

    @Schema(description = "本月服务量")
    private Long monthServiceNum;

    @Schema(description = "总服务量")
    private Long totalServiceNum;
}
