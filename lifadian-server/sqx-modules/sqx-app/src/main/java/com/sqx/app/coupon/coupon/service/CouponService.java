package com.sqx.app.coupon.coupon.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.app.coupon.coupon.domain.bo.CouponInfoBo;
import com.sqx.app.coupon.coupon.domain.bo.CouponPageBo;
import com.sqx.app.coupon.coupon.domain.bo.CouponSaveBo;
import com.sqx.app.coupon.coupon.domain.bo.CouponUpdateBo;
import com.sqx.app.coupon.coupon.domain.vo.CouponVo;

/**
 * 优惠券 服务类
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-07-07 15:20:01
 */
public interface CouponService {

    void saveInfo(CouponSaveBo couponSaveBo);

    IPage<CouponVo> pageInfo(CouponPageBo couponPageBo);

    CouponVo info(CouponInfoBo couponInfoBo);

    void updateInfo(CouponUpdateBo couponUpdateBo);

    void delete(CouponInfoBo couponInfoBo);
}
