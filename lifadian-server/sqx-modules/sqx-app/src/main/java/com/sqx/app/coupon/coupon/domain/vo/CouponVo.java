package com.sqx.app.coupon.coupon.domain.vo;

import com.sqx.app.coupon.coupon.domain.entity.Coupon;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-07-07 15:20:01
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class CouponVo extends Coupon{

    @Schema(description = "是否已领取 true=已领取 false=未领取")
    private Boolean exists;
}
