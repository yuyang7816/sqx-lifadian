package com.sqx.app.statistics.domain;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

/**
 * @author chengming
 * @since 2026/3/16
 */
@Data
public class OrderLineVO {

    @Schema(description = "日期")
    private List<String> xDates;

    @Schema(description = "总订单数")
    private List<Long> totals;

    @Schema(description = "未支付")
    private List<Long> unpaidCount;

    @Schema(description = "已支付")
    private List<Long> paidCounts;

    @Schema(description = "已完成")
    private List<Long> completedCounts;

    @Schema(description = "已取消")
    private List<Long> cancelledCounts;

    @Schema(description = "退款中")
    private List<Long> refundingCounts;

    @Schema(description = "已退款")
    private List<Long> refundedCounts;
}
