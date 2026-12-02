package com.sqx.app.coupon.coupon.domain.bo;

import com.sqx.common.mybatis.domain.PageParam ;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-07-07 15:20:01
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class CouponPageBo extends PageParam {

    @Schema(description = "用户id", hidden = true)
    private Long userId;

    @Schema(description = "优惠券名称")
    private String name;

    @Schema(description = "优惠券状态")
    private Integer status;
}
