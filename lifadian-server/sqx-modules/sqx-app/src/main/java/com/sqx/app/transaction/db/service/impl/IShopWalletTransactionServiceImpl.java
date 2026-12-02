package com.sqx.app.transaction.db.service.impl;

import com.sqx.app.transaction.domain.entity.ShopWalletTransaction;
import com.sqx.app.transaction.db.mapper.ShopWalletTransactionMapper;
import com.sqx.app.transaction.db.service.IShopWalletTransactionService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * <p>
 * 店铺金额交易详情 服务实现类
 * </p>
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2026-01-26 13:55:04
 */
@Service
public class IShopWalletTransactionServiceImpl extends ServiceImpl<ShopWalletTransactionMapper, ShopWalletTransaction> implements IShopWalletTransactionService {

    @Override
    public BigDecimal sumShopProfit(Long shopId, LocalDateTime startTime, LocalDateTime endTime) {
        return this.baseMapper.sumShopProfit(shopId, startTime, endTime);
    }

    @Override
    public void saveShopProfit(Long shopId, BigDecimal amount) {
        ShopWalletTransaction shopWalletTransaction = new ShopWalletTransaction();
        shopWalletTransaction.setShopId(shopId);
        shopWalletTransaction.setAmount(amount);
        shopWalletTransaction.setTitle("收益到账");
        shopWalletTransaction.setContent("收益到账: " + amount);
        shopWalletTransaction.setDirection(1);

        this.save(shopWalletTransaction);
    }

    @Override
    public void withdraw(Long shopId, BigDecimal amount) {
        ShopWalletTransaction shopWalletTransaction = new ShopWalletTransaction();
        shopWalletTransaction.setShopId(shopId);
        shopWalletTransaction.setAmount(amount);
        shopWalletTransaction.setTitle("提现");
        shopWalletTransaction.setContent("提现: " + amount);
        shopWalletTransaction.setDirection(2);

        this.save(shopWalletTransaction);
    }
}
