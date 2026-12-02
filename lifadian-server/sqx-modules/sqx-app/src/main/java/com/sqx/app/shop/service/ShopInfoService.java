package com.sqx.app.shop.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.app.shop.domain.bo.*;
import com.sqx.app.shop.domain.entity.ShopInfo;
import com.sqx.app.shop.domain.vo.ShopInfoVo;

/**
 * 店铺信息 服务类
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-06-26 14:27:01
 */
public interface ShopInfoService {

    void saveInfo(ShopInfoSaveBo shopInfoSaveBo);

    IPage<ShopInfoVo> pageInfo(ShopInfoPageBo shopInfoPageBo);

    ShopInfoVo info(ShopInfoInfoBo shopInfoInfoBo);

    void updateInfo(ShopInfoUpdateBo shopInfoUpdateBo);

    void delete(ShopInfoInfoBo shopInfoInfoBo);

    ShopInfoVo near(ShopInfoNearBo shopInfoNearBo);

    void apply(ShopInfoApplyBo shopInfoApplyBo);

    void audit(ShopAuditBo shopAuditBo);

    ShopInfo myShop();

    void updateStatus(ShopInfoUpdateStatusBo shopInfoUpdateStatusBo);
}
