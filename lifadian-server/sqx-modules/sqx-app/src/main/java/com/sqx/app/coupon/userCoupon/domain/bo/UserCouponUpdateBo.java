package com.sqx.app.coupon.userCoupon.domain.bo;

import lombok.Data;
import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-07-07 15:20:20
 */
@Data
public class UserCouponUpdateBo {

    @Schema(description = "id")
    private Long id;

    @Schema(description = "用户id")
    private Long userId;

    @Schema(description = "优惠券名称")
    private String couponName;

    @Schema(description = "优惠券图片")
    private String couponPic;

    @Schema(description = "优惠券金额")
    private BigDecimal amount;

    @Schema(description = "优惠券可使用订单最低金额")
    private BigDecimal minAmount;

    @Schema(description = "优惠券状态 0正常  1已使用  2已失效")
    private Integer status;

    @Schema(description = "有效天数")
    private Integer expireDay;

    @Schema(description = "优惠券过期时间")
    private LocalDateTime expireTime;

    @Schema(description = "优惠券使用时间")
    private LocalDateTime useTime;
}
