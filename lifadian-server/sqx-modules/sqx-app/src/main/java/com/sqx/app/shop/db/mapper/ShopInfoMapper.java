package com.sqx.app.shop.db.mapper;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.app.shop.domain.bo.ShopInfoPageBo;
import com.sqx.app.shop.domain.entity.ShopInfo;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.sqx.app.shop.domain.vo.ShopInfoVo;
import org.apache.ibatis.annotations.Param;

import java.math.BigDecimal;

/**
 * <p>
 * 店铺信息 Mapper 接口
 * </p>
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-06-26 14:27:01
 */
public interface ShopInfoMapper extends BaseMapper<ShopInfo> {

    ShopInfoVo near(@Param("lat") BigDecimal lat, @Param("lng") BigDecimal lng);

    void incrAmount(@Param("shopId") Long shopId, @Param("amount") BigDecimal amount);

    void decrAmount(@Param("shopId") Long shopId, @Param("amount") BigDecimal amount);

    IPage<ShopInfoVo> pageInfo(Page<ShopInfo> initPage, @Param("param") ShopInfoPageBo shopInfoPageBo);
}
