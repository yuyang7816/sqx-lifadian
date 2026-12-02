package com.sqx.app.appointment.domain.bo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDate;

/**
 * @author chengming
 * @since 2025/6/30
 */
@Data
public class AppointmentMakeBo {

    @Schema(description = "用户ID")
    private Long userId;

    @Schema(description = "店铺ID")
    private Long shopId;

    @Schema(description = "发型师ID")
    private Long hairdresserId;

    @Schema(description = "服务项目ID")
    private Long itemId;

    @Schema(description = "预约日期")
    private LocalDate appointmentDate;

    @Schema(description = "时间段ID")
    private Long timePeriodId;
}
