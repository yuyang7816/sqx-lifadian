package com.sqx.app.withdrawal.domain.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-06-20 14:34:30
 */
@Getter
@Setter
@TableName("withdrawal")
@Schema(name = "Withdrawal", description = "")
public class Withdrawal implements Serializable {

    private static final long serialVersionUID = 1L;
    @Schema(description = "申请提现id")
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    @Schema(description = "用户id")
    @TableField("user_id")
    private Long userId;

    @Schema(description = "提现金额")
    @TableField("amount")
    private BigDecimal amount;

    @Schema(description = "实际到账金额")
    @TableField("out_amount")
    private BigDecimal outAmount;

    @Schema(description = "平台服务费")
    @TableField("service_fee")
    private BigDecimal serviceFee;

    @Schema(description = "转账时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @TableField("out_time")
    private LocalDateTime outTime;

    @Schema(description = "订单编号")
    @TableField("order_no")
    private String orderNo;

    @Schema(description = "状态 0待转账 1成功 -1退款")
    @TableField("state")
    private Integer state;

    @Schema(description = "退款原因")
    @TableField("refund")
    private String refund;

    @Schema(description = "提现方式 1支付宝 2微信")
    @TableField("type")
    private Integer type;

    @Schema(description = "1=用户 2=店铺")
    private Integer userType;

    @Schema(description = "店铺id")
    private Long shopId;

    @Schema(description = "申请时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @TableField(value = "create_time", fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    @Schema(description = "更新时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @TableField(value = "update_time", fill = FieldFill.UPDATE)
    private LocalDateTime updateTime;

}
