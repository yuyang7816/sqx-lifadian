package com.sqx.app.order.domain.vo;

import com.sqx.app.order.domain.entity.Orders;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDate;
import java.time.LocalTime;

/**
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-07-07 10:09:56
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class OrdersVo extends Orders {

    @Schema(description = "用户名")
    private String userName;

    @Schema(description = "手机号")
    private String phone;

    @Schema(description = "头像")
    private String avatar;

    @Schema(description = "店铺名称")
    private String shopName;

    @Schema(description = "店铺描述")
    private String shopDescription;

    @Schema(description = "店铺图片")
    private String shopImg;

    @Schema(description = "发型师姓名")
    private String hairdresserName;

    @Schema(description = "服务项目名称")
    private String itemName;

    @Schema(description = "预约日期")
    private LocalDate appointmentDate;

    @Schema(description = "预约开始时间")
    private LocalTime startTime;

    @Schema(description = "预约结束时间")
    private LocalTime endTime;

    @Schema(description = "商铺id")
    private Long shopId;

    @Schema(description = "发型师id")
    private Long hairdresserId;

    @Schema(description = "时间段id")
    private Long timePeriodId;

    @Schema(description = "服务项目id")
    private Long itemId;

    @Schema(description = "是否评论过")
    private Boolean isComment;
}
