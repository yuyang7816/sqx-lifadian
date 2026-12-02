package com.sqx.app.coupon.userCoupon.domain.bo;

import com.baomidou.mybatisplus.annotation.TableField;
import com.sqx.common.mybatis.domain.PageParam ;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-07-07 15:20:20
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class UserCouponPageBo extends PageParam {

    @Schema(description = "优惠券状态 0正常  1已使用  2已失效")
    private Integer status;

    private Long userId;
}
