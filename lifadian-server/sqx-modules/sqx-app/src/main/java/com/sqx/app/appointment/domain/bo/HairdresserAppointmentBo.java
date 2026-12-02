package com.sqx.app.appointment.domain.bo;

import com.baomidou.mybatisplus.annotation.TableField;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDate;

/**
 * @author chengming
 * @since 2025/6/27
 */
@Data
public class HairdresserAppointmentBo {

    @Schema(description = "发型师ID")
    private Long hairdresserId;

    @Schema(description = "预约日期")
    private LocalDate appointmentDate;
}
