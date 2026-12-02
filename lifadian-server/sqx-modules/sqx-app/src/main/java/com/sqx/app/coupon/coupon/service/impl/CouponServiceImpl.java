package com.sqx.app.coupon.coupon.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.app.coupon.coupon.domain.vo.CouponVo;
import com.sqx.app.coupon.coupon.db.service.ICouponService;
import com.sqx.app.coupon.coupon.domain.bo.CouponInfoBo;
import com.sqx.app.coupon.coupon.domain.bo.CouponPageBo;
import com.sqx.app.coupon.coupon.domain.bo.CouponSaveBo;
import com.sqx.app.coupon.coupon.domain.bo.CouponUpdateBo;
import com.sqx.app.coupon.coupon.domain.entity.Coupon;
import com.sqx.app.coupon.coupon.service.CouponService;
import com.sqx.app.coupon.userCoupon.db.service.IUserCouponService;
import com.sqx.app.coupon.userCoupon.domain.entity.UserCoupon;
import com.sqx.common.core.exception.BizException;
import com.sqx.common.mybatis.utils.PageUtil;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * 优惠券 服务实现类
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-07-07 15:20:01
 */
@Service
public class CouponServiceImpl implements CouponService {

    @Resource
    private ICouponService iCouponService;
    @Resource
    private IUserCouponService iUserCouponService;

    @Override
    public void saveInfo(CouponSaveBo couponSaveBo) {
        Coupon coupon = new Coupon();
        BeanUtils.copyProperties(couponSaveBo, coupon);

        iCouponService.save(coupon);
    }

    @Override
    public IPage<CouponVo> pageInfo(CouponPageBo couponPageBo) {
        Page<Coupon> initPage = PageUtil.initPage(couponPageBo.getPage(), couponPageBo.getLimit());

        QueryWrapper<Coupon> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .like(StringUtils.isNotBlank(couponPageBo.getName()), Coupon::getName, couponPageBo.getName())
                .orderByDesc(Coupon::getCreateTime);

        IPage<Coupon> iPage = iCouponService.page(initPage, queryWrapper);
        List<CouponVo> voList = new ArrayList<>();
        if (CollectionUtils.isNotEmpty(iPage.getRecords())) {
            for (Coupon record : iPage.getRecords()) {
                CouponVo vo = new CouponVo();
                BeanUtils.copyProperties(record, vo);

                boolean exists = iUserCouponService.exists(new LambdaQueryWrapper<UserCoupon>()
                        .eq(UserCoupon::getUserId, couponPageBo.getUserId())
                        .eq(UserCoupon::getCouponId, record.getId())
                );

                vo.setExists(exists);
                voList.add(vo);
            }
        }

        IPage<CouponVo> voIPage = PageUtil.copyPage(iPage, voList);
        return voIPage;
    }

    @Override
    public CouponVo info(CouponInfoBo couponInfoBo) {
        Coupon coupon = iCouponService.getById(couponInfoBo.getId());
        if (Objects.isNull(coupon)) {
            throw new BizException("信息不存在");
        }

        CouponVo vo = new CouponVo();
        BeanUtils.copyProperties(coupon, vo);
        return vo;
    }

    @Override
    public void updateInfo(CouponUpdateBo couponUpdateBo) {
        Coupon coupon = new Coupon();
        BeanUtils.copyProperties(couponUpdateBo, coupon);

        iCouponService.updateById(coupon);
    }

    @Override
    public void delete(CouponInfoBo couponInfoBo) {
        iCouponService.removeById(couponInfoBo.getId());
    }
}
