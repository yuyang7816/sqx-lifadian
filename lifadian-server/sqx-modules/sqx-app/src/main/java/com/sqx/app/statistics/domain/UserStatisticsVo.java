package com.sqx.app.statistics.domain;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author chengming
 * @since 2025/9/28
 */
@Data
public class UserStatisticsVo {

    @Schema(description = "总用户数")
    private Long totalCount;

    @Schema(description = "会员数")
    private Long vipCount;

    @Schema(description = "普通用户数")
    private Long normalCount;

    @Schema(description = "店长数")
    private Long shopCount;

    @Schema(description = "理发师数")
    private Long hairdresserCount;
}
