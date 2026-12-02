package com.sqx.app.statistics.domain;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;

/**
 * @author chengming
 * @since 2026/3/17
 */
@Data
public class OrderStatisticsVO {

    private List<DataInfo> dataInfos;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class DataInfo {
        @Schema(description = "状态")
        private Integer status;

        @Schema(description = "状态说明")
        private String desc;

        @Schema(description = "金额")
        private Long count;
    }
}
