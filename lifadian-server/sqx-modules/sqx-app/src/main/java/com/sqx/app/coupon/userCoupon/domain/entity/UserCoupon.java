package com.sqx.app.coupon.userCoupon.domain.entity;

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
 * 用户优惠券表
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-07-07 15:20:20
 */
@Getter
@Setter
@TableName("user_coupon")
@Schema(name = "UserCoupon", description = "用户优惠券表")
public class UserCoupon implements Serializable {

    private static final long serialVersionUID = 1L;
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    @Schema(description = "用户id")
    @TableField("user_id")
    private Long userId;

    @Schema(description = "优惠券id")
    private Long couponId;

    @Schema(description = "优惠券名称")
    @TableField("coupon_name")
    private String couponName;

    @Schema(description = "优惠券图片")
    @TableField("coupon_img")
    private String couponImg;

    @Schema(description = "优惠券金额")
    @TableField("amount")
    private BigDecimal amount;

    @Schema(description = "优惠券可使用订单最低金额")
    @TableField("min_amount")
    private BigDecimal minAmount;

    @Schema(description = "优惠券状态 0正常  1已使用  2已失效")
    @TableField("status")
    private Integer status;

    @Schema(description = "有效天数")
    @TableField("expire_day")
    private Integer expireDay;

    @Schema(description = "优惠券过期时间")
    @TableField("expire_time")
    private LocalDateTime expireTime;

    @Schema(description = "优惠券使用时间")
    @TableField("use_time")
    private LocalDateTime useTime;

    @Schema(description = "优惠券领取时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @TableField(value = "create_time", fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    @Schema(description = "更新时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @TableField(value = "update_time", fill = FieldFill.UPDATE)
    private LocalDateTime updateTime;

}
