package com.sqx.app.appointment.domain.bo;

import lombok.Data;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDate;
import java.time.LocalTime;

/**
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-06-27 09:50:04
 */
@Data
public class AppointmentUpdateBo {

    @Schema(description = "id")
    private Long id;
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
    @Schema(description = "起始时间")
    private LocalTime startTime;
    @Schema(description = "结束时间")
    private LocalTime endTime;
    @Schema(description = "预约状态 1: 正常 2:取消")
    private Integer status;
}
