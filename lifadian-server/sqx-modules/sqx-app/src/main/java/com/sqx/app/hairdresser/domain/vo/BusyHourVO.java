package com.sqx.app.hairdresser.domain.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

/**
 * @author chengming
 * @since 2026/2/2
 */
@Data
public class BusyHourVO {

    @Schema(description = "忙时")
    private List<DayBusyInfo> dayBusyInfos;

    @Data
    public static class DayBusyInfo {
        @JsonFormat(pattern = "yyyy-MM-dd")
        @Schema(description = "日期")
        private LocalDate date;

        @Schema(description = "当天是否有预约")
        private Boolean hasAppointment;

        @Schema(description = "时间段")
        private List<TimeSlot> timeSlots;
    }

    @Data
    public static class TimeSlot {
        @Schema(description = "时间段ID")
        private Long timePeriodId;

        @JsonFormat(pattern = "HH:mm:ss")
        @Schema(description = "开始时间")
        private LocalTime startTime;

        @JsonFormat(pattern = "HH:mm:ss")
        @Schema(description = "结束时间")
        private LocalTime endTime;

        @Schema(description = "是否繁忙")
        private boolean busy;
    }
}
