package com.sqx.app.shop.db.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.app.shop.domain.bo.ShopInfoPageBo;
import com.sqx.app.shop.domain.entity.ShopInfo;
import com.sqx.app.shop.db.mapper.ShopInfoMapper;
import com.sqx.app.shop.db.service.IShopInfoService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sqx.app.shop.domain.vo.ShopInfoVo;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import javax.annotation.Resource;
import java.math.BigDecimal;

/**
 * <p>
 * 店铺信息 服务实现类
 * </p>
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-06-26 14:27:01
 */
@Service
public class IShopInfoServiceImpl extends ServiceImpl<ShopInfoMapper, ShopInfo> implements IShopInfoService {

    @Resource
    private ShopInfoMapper shopInfoMapper;

    @Override
    public ShopInfoVo near(BigDecimal lat, BigDecimal lng) {
        return shopInfoMapper.near(lat, lng);
    }

    @Override
    public void incrAmount(Long shopId, BigDecimal amount) {
        this.baseMapper.incrAmount(shopId, amount);
    }

    @Override
    public void decrAmount(Long shopId, BigDecimal amount) {
        this.baseMapper.decrAmount(shopId, amount);
    }

    @Override
    public IPage<ShopInfoVo> pageInfo(Page<ShopInfo> initPage, ShopInfoPageBo shopInfoPageBo) {
        return this.baseMapper.pageInfo(initPage, shopInfoPageBo);
    }
}
