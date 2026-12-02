package com.sqx.app.coupon.userCoupon.db.service.impl;

import com.sqx.app.coupon.userCoupon.domain.entity.UserCoupon;
import com.sqx.app.coupon.userCoupon.db.mapper.UserCouponMapper;
import com.sqx.app.coupon.userCoupon.db.service.IUserCouponService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * <p>
 * 用户优惠券表 服务实现类
 * </p>
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-07-07 15:20:20
 */
@Service
public class IUserCouponServiceImpl extends ServiceImpl<UserCouponMapper, UserCoupon> implements IUserCouponService {

    @Override
    public BigDecimal sumAmount(Integer status, LocalDateTime startTime, LocalDateTime endTime) {
        return this.baseMapper.sumAmount(status, startTime, endTime);
    }
}
