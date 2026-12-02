package com.sqx.app.statistics.domain;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author chengming
 * @since 2025/9/28
 */
@Data
public class IndexStatisticsVo {

    @Schema(description = "总用户数")
    private Long totalUserCount;

    @Schema(description = "今日新增用户数")
    private Long todayUserCount;

    @Schema(description = "本月新增用户数")
    private Long monthUserCount;

    @Schema(description = "本年新增用户数")
    private Long yearUserCount;

    @Schema(description = "总店铺数")
    private Long totalShopCount;

    @Schema(description = "今日新增店铺数")
    private Long todayShopCount;

    @Schema(description = "本月新增店铺数")
    private Long monthShopCount;

    @Schema(description = "本年新增店铺树")
    private Long yearShopCount;
}
