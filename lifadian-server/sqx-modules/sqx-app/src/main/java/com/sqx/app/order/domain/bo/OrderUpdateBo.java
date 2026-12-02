package com.sqx.app.order.domain.bo;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import io.swagger.v3.oas.annotations.media.Schema;
import org.springframework.format.annotation.DateTimeFormat;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-07-07 10:09:56
 */
@Data
public class OrderUpdateBo {

    @Schema(description = "id")
    private Long id;
    @Schema(description = "预约时间id")
    private Long timePeriodId;
    @Schema(description = "订单编号")
    private Long orderNo;
    @Schema(description = "预约id")
    private Long appointmentId;
    @Schema(description = "用户id")
    private Long userId;
    @Schema(description = "优惠券id")
    private Long couponId;
    @Schema(description = "金额")
    private BigDecimal amount;
    @Schema(description = "订单状态 0:未支付 1:已支付 2:已完成 3:已取消")
    private Integer status;
    @Schema(description = "订单类型 1:预约订单")
    private Integer type;
    @Schema(description = "预约日期")
    @JsonFormat(pattern = "yyyy-MM-dd")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate appointmentDate;

    @Schema(description = "预约姓名")
    private String appointmentName;

    @Schema(description = "预约手机号")
    private String appointmentPhone;

}
