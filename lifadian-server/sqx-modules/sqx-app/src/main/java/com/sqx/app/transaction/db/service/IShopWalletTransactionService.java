package com.sqx.app.transaction.db.service;

import com.sqx.app.transaction.domain.entity.ShopWalletTransaction;
import com.baomidou.mybatisplus.extension.service.IService;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * <p>
 * 店铺金额交易详情 服务类
 * </p>
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2026-01-26 13:55:04
 */
public interface IShopWalletTransactionService extends IService<ShopWalletTransaction> {

    BigDecimal sumShopProfit(Long shopId, LocalDateTime startTime, LocalDateTime endTime);

    void saveShopProfit(Long shopId, BigDecimal amount);

    void withdraw(Long shopId, BigDecimal amount);
}
