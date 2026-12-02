package com.sqx.app.transaction.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.app.transaction.domain.bo.ShopWalletTransactionInfoBo;
import com.sqx.app.transaction.domain.bo.ShopWalletTransactionPageBo;
import com.sqx.app.transaction.domain.bo.ShopWalletTransactionSaveBo;
import com.sqx.app.transaction.domain.bo.ShopWalletTransactionUpdateBo;
import com.sqx.app.transaction.domain.vo.ShopWalletTransactionVo;

/**
 * 店铺金额交易详情 服务类
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2026-01-26 13:55:04
 */
public interface ShopWalletTransactionService {

    void saveInfo(ShopWalletTransactionSaveBo shopWalletTransactionSaveBo);

    IPage<ShopWalletTransactionVo> pageInfo(ShopWalletTransactionPageBo shopWalletTransactionPageBo);

    ShopWalletTransactionVo info(ShopWalletTransactionInfoBo shopWalletTransactionInfoBo);

    void updateInfo(ShopWalletTransactionUpdateBo shopWalletTransactionUpdateBo);

    void delete(ShopWalletTransactionInfoBo shopWalletTransactionInfoBo);
}
