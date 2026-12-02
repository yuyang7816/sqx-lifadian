package com.sqx.app.shop.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.app.shop.domain.bo.*;
import com.sqx.app.shop.domain.vo.ShopInfoVo;
import com.sqx.app.shop.db.service.IShopInfoService;
import com.sqx.app.shop.domain.entity.ShopInfo;
import com.sqx.app.shop.service.ShopInfoService;
import com.sqx.common.core.exception.BizException;
import com.sqx.common.mybatis.utils.PageUtil;
import com.sqx.common.shiro.utils.UserContextHolder;
import com.sqx.domain.db.entity.UserEntity;
import com.sqx.domain.db.service.IUserService;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Objects;

/**
 * 店铺信息 服务实现类
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-06-26 14:27:01
 */
@Service
public class ShopInfoServiceImpl implements ShopInfoService {

    @Resource
    private IShopInfoService iShopInfoService;
    @Resource
    private IUserService iUserService;

    @Override
    public void saveInfo(ShopInfoSaveBo shopInfoSaveBo) {
        ShopInfo shopInfo = new ShopInfo();
        BeanUtils.copyProperties(shopInfoSaveBo, shopInfo);
        shopInfo.setStatus(0);

        iShopInfoService.save(shopInfo);
    }

    @Override
    public IPage<ShopInfoVo> pageInfo(ShopInfoPageBo shopInfoPageBo) {
        Page<ShopInfo> initPage = PageUtil.initPage(shopInfoPageBo.getPage(), shopInfoPageBo.getLimit());

        IPage<ShopInfoVo> voIPage = iShopInfoService.pageInfo(initPage, shopInfoPageBo);
        return voIPage;
    }

    @Override
    public ShopInfoVo info(ShopInfoInfoBo shopInfoInfoBo) {
        ShopInfo shopInfo = iShopInfoService.getById(shopInfoInfoBo.getShopId());
        if (Objects.isNull(shopInfo)) {
            throw new BizException("信息不存在");
        }

        ShopInfoVo vo = new ShopInfoVo();
        BeanUtils.copyProperties(shopInfo, vo);
        return vo;
    }

    @Override
    public void updateInfo(ShopInfoUpdateBo shopInfoUpdateBo) {
        ShopInfo shopInfo = new ShopInfo();
        BeanUtils.copyProperties(shopInfoUpdateBo, shopInfo);
        shopInfo.setStatus(2);

        iShopInfoService.updateById(shopInfo);
    }

    @Override
    public void delete(ShopInfoInfoBo shopInfoInfoBo) {
        iShopInfoService.removeById(shopInfoInfoBo.getShopId());
    }

    @Override
    public ShopInfoVo near(ShopInfoNearBo shopInfoNearBo) {
        ShopInfoVo vo = iShopInfoService.near(shopInfoNearBo.getLat(), shopInfoNearBo.getLng());
        return vo;
    }

    @Override
    public void apply(ShopInfoApplyBo shopInfoApplyBo) {
        ShopInfo shopInfo = new ShopInfo();
        BeanUtils.copyProperties(shopInfoApplyBo, shopInfo);
        shopInfo.setUserId(UserContextHolder.getAppUserId());
        shopInfo.setStatus(2);

        iShopInfoService.save(shopInfo);
    }

    @Override
    public void audit(ShopAuditBo shopAuditBo) {
        ShopInfo shopInfo = iShopInfoService.getById(shopAuditBo.getShopId());
        if (Objects.isNull(shopInfo)) {
            throw new BizException("店铺信息不存在");
        }

        iShopInfoService.update(new LambdaUpdateWrapper<ShopInfo>()
                .eq(ShopInfo::getShopId, shopAuditBo.getShopId())
                .set(ShopInfo::getStatus, shopAuditBo.getStatus())
                .set(ShopInfo::getReason, shopAuditBo.getReason())
        );

        iUserService.update(new LambdaUpdateWrapper<UserEntity>()
                .eq(UserEntity::getUserId, shopInfo.getUserId())
                .set(UserEntity::getIsShop, 1)
        );
    }

    @Override
    public ShopInfo myShop() {
        ShopInfo shopInfo = iShopInfoService.getOne(new LambdaQueryWrapper<ShopInfo>()
                .eq(ShopInfo::getUserId, UserContextHolder.getAppUserId())
        );

        return shopInfo;
    }

    @Override
    public void updateStatus(ShopInfoUpdateStatusBo shopInfoUpdateStatusBo) {
        iShopInfoService.update(new ShopInfo(), new LambdaUpdateWrapper<ShopInfo>()
                .eq(ShopInfo::getShopId, shopInfoUpdateStatusBo.getShopId())
                .set(ShopInfo::getStatus, shopInfoUpdateStatusBo.getStatus())
        );
    }
}
