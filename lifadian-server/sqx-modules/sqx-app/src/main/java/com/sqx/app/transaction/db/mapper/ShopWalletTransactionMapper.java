package com.sqx.app.transaction.db.mapper;

import com.sqx.app.transaction.domain.entity.ShopWalletTransaction;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * <p>
 * 店铺金额交易详情 Mapper 接口
 * </p>
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2026-01-26 13:55:04
 */
public interface ShopWalletTransactionMapper extends BaseMapper<ShopWalletTransaction> {

    BigDecimal sumShopProfit(@Param("shopId") Long shopId, @Param("startTime") LocalDateTime startTime, @Param("endTime") LocalDateTime endTime);
}
