package com.sqx.app.timePeriod.domain.bo;

import lombok.Data;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;

/**
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-06-30 10:10:28
 */
@Data
public class TimePeriodUpdateBo {

    @Schema(description = "id")
    private Long id;

    @Schema(description = "开始时间")
    private LocalDateTime startTime;

    @Schema(description = "结束时间")
    private LocalDateTime endTime;
}
