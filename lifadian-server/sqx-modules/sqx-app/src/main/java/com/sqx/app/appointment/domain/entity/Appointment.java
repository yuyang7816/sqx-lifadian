package com.sqx.app.appointment.domain.entity;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

/**
 * 预约时间
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-06-27 09:50:04
 */
@Getter
@Setter
@TableName("lf_appointment")
@Schema(name = "Appointment", description = "预约时间")
public class Appointment implements Serializable {

    private static final long serialVersionUID = 1L;
    @Schema(description = "id")
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    @Schema(description = "用户ID")
    @TableField("user_id")
    private Long userId;

    @Schema(description = "店铺ID")
    @TableField("shop_id")
    private Long shopId;

    @Schema(description = "发型师ID")
    @TableField("hairdresser_id")
    private Long hairdresserId;

    @Schema(description = "服务项目ID")
    @TableField("item_id")
    private Long itemId;

    @Schema(description = "时间段ID")
    private Long timePeriodId;

    @Schema(description = "预约日期")
    @TableField("appointment_date")
    private LocalDate appointmentDate;

    @Schema(description = "预约状态 1: 正常 2:取消 3: 待支付")
    @TableField("status")
    private Integer status;

    @Schema(description = "核销时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime verifyTime;

    @Schema(description = "创建时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @TableField(value = "create_time", fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    @Schema(description = "更新时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @TableField(value = "update_time", fill = FieldFill.UPDATE)
    private LocalDateTime updateTime;

}
