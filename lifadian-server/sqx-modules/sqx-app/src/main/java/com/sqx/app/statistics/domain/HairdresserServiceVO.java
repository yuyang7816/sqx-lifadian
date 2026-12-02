package com.sqx.app.statistics.domain;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author chengming
 * @since 2026/1/26
 */
@Data
public class HairdresserServiceVO {

    @Schema(description = "待服务")
    private Long wait;

    @Schema(description = "已完成")
    private Long complete;

    @Schema(description = "已取消")
    private Long cancel;
}
