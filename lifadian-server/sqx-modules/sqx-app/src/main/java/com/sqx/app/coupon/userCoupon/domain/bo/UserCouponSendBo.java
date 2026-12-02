package com.sqx.app.coupon.userCoupon.domain.bo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author chengming
 * @since 2025/12/11
 */
@Data
public class UserCouponSendBo {

    @Schema(description = "优惠券ID")
    private Long couponId;

    @Schema(description = "用户ID")
    private Long userId;

    @Schema(description = "赠送数量")
    private Integer num;
}
