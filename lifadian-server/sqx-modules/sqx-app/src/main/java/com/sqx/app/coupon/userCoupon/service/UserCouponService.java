package com.sqx.app.coupon.userCoupon.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.app.coupon.userCoupon.domain.bo.*;
import com.sqx.app.coupon.userCoupon.domain.vo.UserCouponVo;

/**
 * 用户优惠券表 服务类
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-07-07 15:20:20
 */
public interface UserCouponService {

    void saveInfo(UserCouponSaveBo userCouponSaveBo);

    IPage<UserCouponVo> pageInfo(UserCouponPageBo userCouponPageBo);

    UserCouponVo info(UserCouponInfoBo userCouponInfoBo);

    void updateInfo(UserCouponUpdateBo userCouponUpdateBo);

    void delete(UserCouponInfoBo userCouponInfoBo);

    void send(UserCouponSendBo userCouponSendBo);
}
