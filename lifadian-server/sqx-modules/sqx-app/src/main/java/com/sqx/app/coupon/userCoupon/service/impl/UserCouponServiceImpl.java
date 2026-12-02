package com.sqx.app.coupon.userCoupon.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.app.coupon.coupon.db.service.ICouponService;
import com.sqx.app.coupon.coupon.domain.entity.Coupon;
import com.sqx.app.coupon.userCoupon.domain.bo.*;
import com.sqx.app.coupon.userCoupon.domain.vo.UserCouponVo;
import com.sqx.app.coupon.userCoupon.db.service.IUserCouponService;
import com.sqx.app.coupon.userCoupon.domain.entity.UserCoupon;
import com.sqx.app.coupon.userCoupon.service.UserCouponService;
import com.sqx.common.core.exception.BizException;
import com.sqx.common.mybatis.utils.PageUtil;
import com.sqx.domain.db.entity.UserEntity;
import com.sqx.domain.db.service.IUserService;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * 用户优惠券表 服务实现类
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-07-07 15:20:20
 */
@Service
public class UserCouponServiceImpl implements UserCouponService {

    @Resource
    private IUserCouponService iUserCouponService;
    @Resource
    private ICouponService iCouponService;
    @Resource
    private IUserService iUserService;

    @Override
    public void saveInfo(UserCouponSaveBo userCouponSaveBo) {
        Coupon coupon = iCouponService.getById(userCouponSaveBo.getCouponId());
        if (Objects.isNull(coupon)) {
            throw new BizException("优惠券不存在");
        }

        UserCoupon userCoupon = new UserCoupon();
        userCoupon.setUserId(userCouponSaveBo.getUserId());
        userCoupon.setCouponId(userCouponSaveBo.getCouponId());
        userCoupon.setCouponName(coupon.getName());
        userCoupon.setCouponImg(coupon.getImg());
        userCoupon.setAmount(coupon.getAmount());
        userCoupon.setMinAmount(coupon.getMinAmount());
        userCoupon.setStatus(0);
        userCoupon.setExpireDay(coupon.getExpireDay());

        LocalDateTime expireTime = LocalDateTime.now().plusDays(userCoupon.getExpireDay());
        userCoupon.setExpireTime(expireTime);

        iUserCouponService.save(userCoupon);
    }

    @Override
    public IPage<UserCouponVo> pageInfo(UserCouponPageBo userCouponPageBo) {
        Page<UserCoupon> initPage = PageUtil.initPage(userCouponPageBo.getPage(), userCouponPageBo.getLimit());

        QueryWrapper<UserCoupon> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .eq(Objects.nonNull(userCouponPageBo.getUserId()), UserCoupon::getUserId, userCouponPageBo.getUserId())
                .eq(Objects.nonNull(userCouponPageBo.getStatus()), UserCoupon::getStatus, userCouponPageBo.getStatus())
                .orderByDesc(UserCoupon::getCreateTime);

        IPage<UserCoupon> iPage = iUserCouponService.page(initPage, queryWrapper);
        List<UserCouponVo> voList = new ArrayList<>();
        if (CollectionUtils.isNotEmpty(iPage.getRecords())) {
            for (UserCoupon record : iPage.getRecords()) {
                UserCouponVo vo = new UserCouponVo();
                BeanUtils.copyProperties(record, vo);

                voList.add(vo);
            }
        }

        IPage<UserCouponVo> voIPage = PageUtil.copyPage(iPage, voList);
        return voIPage;
    }

    @Override
    public UserCouponVo info(UserCouponInfoBo userCouponInfoBo) {
        UserCoupon userCoupon = iUserCouponService.getById(userCouponInfoBo.getId());
        if (Objects.isNull(userCoupon)) {
            throw new BizException("信息不存在");
        }

        UserCouponVo vo = new UserCouponVo();
        BeanUtils.copyProperties(userCoupon, vo);
        return vo;
    }

    @Override
    public void updateInfo(UserCouponUpdateBo userCouponUpdateBo) {
        UserCoupon userCoupon = new UserCoupon();
        BeanUtils.copyProperties(userCouponUpdateBo, userCoupon);

        iUserCouponService.updateById(userCoupon);
    }

    @Override
    public void delete(UserCouponInfoBo userCouponInfoBo) {
        iUserCouponService.removeById(userCouponInfoBo.getId());
    }

    @Override
    public void send(UserCouponSendBo userCouponSendBo) {
        UserEntity userEntity = iUserService.getById(userCouponSendBo.getUserId());
        if (Objects.isNull(userEntity)) {
            throw new BizException("用户信息不存在");
        }

        Coupon coupon = iCouponService.getById(userCouponSendBo.getCouponId());
        if (Objects.isNull(coupon)) {
            throw new BizException("优惠券信息不存在");
        }

        for (int i = 0; i < userCouponSendBo.getNum(); i++) {
            UserCoupon userCoupon = new UserCoupon();
            userCoupon.setUserId(userEntity.getUserId());
            userCoupon.setCouponId(userCouponSendBo.getCouponId());
            userCoupon.setCouponName(coupon.getName());
            userCoupon.setCouponImg(coupon.getImg());
            userCoupon.setAmount(coupon.getAmount());
            userCoupon.setMinAmount(coupon.getMinAmount());
            userCoupon.setStatus(0);
            userCoupon.setExpireDay(coupon.getExpireDay());
            userCoupon.setExpireTime(LocalDateTime.now().plusDays(coupon.getExpireDay()));
            iUserCouponService.save(userCoupon);
        }
    }
}
