package com.sqx.app.coupon.userCoupon.db.service;

import com.sqx.app.coupon.userCoupon.domain.entity.UserCoupon;
import com.baomidou.mybatisplus.extension.service.IService;
import io.swagger.v3.oas.models.security.SecurityScheme;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * <p>
 * 用户优惠券表 服务类
 * </p>
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-07-07 15:20:20
 */
public interface IUserCouponService extends IService<UserCoupon> {

    BigDecimal sumAmount(Integer status, LocalDateTime startTime, LocalDateTime endTime);
}
