package com.sqx.app.appointment.domain.vo;

import com.sqx.app.appointment.domain.entity.Appointment;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;
import java.time.LocalTime;

/**
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-06-27 09:50:04
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class AppointmentVo extends Appointment{

    @Schema(description = "用户名")
    private String userName;

    @Schema(description = "手机号")
    private String phone;

    @Schema(description = "头像")
    private String avatar;

    @Schema(description = "服务项目名称")
    private String serviceItemName;

    @Schema(description = "理发师名称")
    private String hairdresserName;

    @Schema(description = "店铺名称")
    private String shopName;

    @Schema(description = "预约起始时间")
    private LocalTime startTime;

    @Schema(description = "预约结束时间")
    private LocalTime endTime;

    @Schema(description = "理发师预约数")
    private Long hairdresserAppointmentNum;

    @Schema(description = "理发师作品数")
    private Long hairdresserProductNum;
}
