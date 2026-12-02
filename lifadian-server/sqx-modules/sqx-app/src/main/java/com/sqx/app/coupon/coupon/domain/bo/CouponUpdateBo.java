package com.sqx.app.coupon.coupon.domain.bo;

import lombok.Data;
import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;

/**
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-07-07 15:20:01
 */
@Data
public class CouponUpdateBo {

    @Schema(description = "id")
    private Long id;

    @Schema(description = "优惠券名称")
    private String name;

    @Schema(description = "优惠券图片")
    private String img;

    @Schema(description = "有效期天数")
    private Integer expireDay;

    @Schema(description = "优惠券可使用订单最低金额")
    private BigDecimal minAmount;

    @Schema(description = "优惠券金额")
    private BigDecimal amount;
}
