package com.sqx.app.shop.db.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.app.shop.domain.bo.ShopInfoPageBo;
import com.sqx.app.shop.domain.entity.ShopInfo;
import com.baomidou.mybatisplus.extension.service.IService;
import com.sqx.app.shop.domain.vo.ShopInfoVo;

import java.math.BigDecimal;

/**
 * <p>
 * 店铺信息 服务类
 * </p>
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-06-26 14:27:01
 */
public interface IShopInfoService extends IService<ShopInfo> {

    ShopInfoVo near(BigDecimal lat, BigDecimal lng);

    void incrAmount(Long shopId, BigDecimal amount);

    void decrAmount(Long userId, BigDecimal amount);

    IPage<ShopInfoVo> pageInfo(Page<ShopInfo> initPage, ShopInfoPageBo shopInfoPageBo);
}
