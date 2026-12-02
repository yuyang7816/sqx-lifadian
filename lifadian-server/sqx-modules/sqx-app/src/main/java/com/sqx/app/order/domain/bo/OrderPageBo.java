package com.sqx.app.order.domain.bo;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.sqx.common.mybatis.domain.PageParam ;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.springframework.format.annotation.DateTimeFormat;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-07-07 10:09:56
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class OrderPageBo extends PageParam {

    @Schema(description = "用户id")
    private Long userId;

    @Schema(description = "订单状态 0:未支付 1:已支付 2:已完成 3:已取消 4:退款中 5:已退款")
    private Integer status;

    @Schema(description = "订单类型 1:预约订单")
    private Integer type;

    @Schema(description = "用户名")
    private String userName;

    @Schema(description = "手机号")
    private String phone;

    @Schema(description = "订单号")
    private String orderNo;

    @Schema(description = "起始时间")
    private LocalDateTime startTime;

    @Schema(description = "结束时间")
    private LocalDateTime endTime;

    @Schema(description = "门店id")
    private Long shopId;

    @Schema(description = "门店名称")
    private String shopName;

    @Schema(description = "发型师id")
    private Long hairdresserId;

    @Schema(description = "发型师名称")
    private String hairdresserName;

    @Schema(description = "服务项目ID")
    private Long itemId;

    @Schema(description = "服务项目ID名称")
    private String itemName;

    @Schema(description = "前端传入的时间（假如查今天）")
    @JsonFormat(pattern = "yyyy-MM-dd")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate time;
}
