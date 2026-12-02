package com.sqx.app.statistics.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.sqx.app.appointment.domain.entity.Appointment;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * @author chengming
 * @since 2026/1/26
 */
@Data
public class HairdresserTodayVO extends Appointment {

    @Schema(description = "项目名称")
    private String itemName;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime startTime;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime endTime;
    private String lat;
    private String lng;
    private String address;

    @Schema(description = "店铺名称")
    private String shopName;

    @Schema(description = "订单ID")
    private Long orderId;

}
