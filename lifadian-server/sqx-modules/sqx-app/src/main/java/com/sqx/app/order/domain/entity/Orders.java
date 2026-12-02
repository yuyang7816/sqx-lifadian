package com.sqx.app.order.domain.entity;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

/**
 * 订单
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-07-07 10:09:56
 */
@Getter
@Setter
@TableName("orders")
@Schema(name = "Orders", description = "订单")
public class Orders implements Serializable {

    private static final long serialVersionUID = 1L;
    @Schema(description = "id")
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    @Schema(description = "订单编号")
    @TableField("order_no")
    private String orderNo;

    @Schema(description = "预约id")
    @TableField("appointment_id")
    private Long appointmentId;

    @Schema(description = "用户id")
    @TableField("user_id")
    private Long userId;

    @Schema(description = "优惠券id")
    @TableField("coupon_id")
    private Long couponId;

    @Schema(description = "金额")
    @TableField("amount")
    private BigDecimal amount;

    @Schema(description = "订单状态 0:未支付 1:已支付 2:已完成 3:已取消 4:退款中 5:已退款")
    @TableField("status")
    private Integer status;

    @Schema(description = "订单类型 1:预约订单")
    @TableField("type")
    private Integer type;

    @Schema(description = "优惠券抵扣金额")
    private BigDecimal couponAmount;

    @Schema(description = "u礼卡ID")
    private Long cardId;

    @Schema(description = "u礼卡抵扣金额")
    private BigDecimal cardAmount;

    @Schema(description = "应付金额")
    private BigDecimal payableAmount;

    @Schema(description = "支付平台 1微信 2支付宝 3paypal 4stripe 5余额")
    private String platform;

    @Schema(description = "核销时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime verifyTime;

    @Schema(description = "预约姓名")
    private String appointmentName;

    @Schema(description = "预约手机号")
    private String appointmentPhone;

    @Schema(description = "创建时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @TableField(value = "create_time", fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    @Schema(description = "更新时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @TableField(value = "update_time", fill = FieldFill.UPDATE)
    private LocalDateTime updateTime;

}
