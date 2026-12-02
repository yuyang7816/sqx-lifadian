package com.sqx.app.coupon.coupon.domain.entity;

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
 * 优惠券
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-07-07 15:20:01
 */
@Getter
@Setter
@TableName("coupon")
@Schema(name = "Coupon", description = "优惠券")
public class Coupon implements Serializable {

    private static final long serialVersionUID = 1L;
    @Schema(description = "id")
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    @Schema(description = "优惠券名称")
    @TableField("name")
    private String name;

    @Schema(description = "优惠券图片")
    @TableField("img")
    private String img;

    @Schema(description = "有效期天数")
    @TableField("expire_day")
    private Integer expireDay;

    @Schema(description = "优惠券可使用订单最低金额")
    @TableField("min_amount")
    private BigDecimal minAmount;

    @Schema(description = "优惠券金额")
    @TableField("amount")
    private BigDecimal amount;

    @Schema(description = "创建时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @TableField(value = "create_time", fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    @Schema(description = "更新时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @TableField(value = "update_time", fill = FieldFill.UPDATE)
    private LocalDateTime updateTime;

}
