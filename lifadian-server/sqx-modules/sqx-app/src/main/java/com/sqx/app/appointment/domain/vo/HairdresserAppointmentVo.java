package com.sqx.app.appointment.domain.vo;

import com.sqx.app.appointment.domain.entity.Appointment;
import com.sqx.app.timePeriod.domain.entity.TimePeriod;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

/**
 * @author chengming
 * @since 2025/6/27
 */
@Data
public class HairdresserAppointmentVo {

    @Schema(description = "时间段")
    private List<TimePeriod> timePeriodList;

    @Schema(description = "已预约时间段")
    private List<Appointment> appointmentList;
}
