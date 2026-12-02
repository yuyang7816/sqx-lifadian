package com.sqx.app.transaction.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.app.transaction.domain.vo.ShopWalletTransactionVo;
import com.sqx.app.transaction.db.service.IShopWalletTransactionService;
import com.sqx.app.transaction.domain.bo.ShopWalletTransactionInfoBo;
import com.sqx.app.transaction.domain.bo.ShopWalletTransactionPageBo;
import com.sqx.app.transaction.domain.bo.ShopWalletTransactionSaveBo;
import com.sqx.app.transaction.domain.bo.ShopWalletTransactionUpdateBo;
import com.sqx.app.transaction.domain.entity.ShopWalletTransaction;
import com.sqx.app.transaction.service.ShopWalletTransactionService;
import com.sqx.common.core.exception.BizException;
import com.sqx.common.mybatis.utils.PageUtil;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * 店铺金额交易详情 服务实现类
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2026-01-26 13:55:04
 */
@Service
public class ShopWalletTransactionServiceImpl implements ShopWalletTransactionService {

    @Resource
    private IShopWalletTransactionService iShopWalletTransactionService;

    @Override
    public void saveInfo(ShopWalletTransactionSaveBo shopWalletTransactionSaveBo) {
        ShopWalletTransaction shopWalletTransaction = new ShopWalletTransaction();
        BeanUtils.copyProperties(shopWalletTransactionSaveBo, shopWalletTransaction);

        iShopWalletTransactionService.save(shopWalletTransaction);
    }

    @Override
    public IPage<ShopWalletTransactionVo> pageInfo(ShopWalletTransactionPageBo shopWalletTransactionPageBo) {
        Page<ShopWalletTransaction> initPage = PageUtil.initPage(shopWalletTransactionPageBo.getPage(), shopWalletTransactionPageBo.getLimit());

        QueryWrapper<ShopWalletTransaction> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .eq(Objects.nonNull(shopWalletTransactionPageBo.getShopId()), ShopWalletTransaction::getShopId, shopWalletTransactionPageBo.getShopId())
                .orderByDesc(ShopWalletTransaction::getCreateTime);

        IPage<ShopWalletTransaction> iPage = iShopWalletTransactionService.page(initPage, queryWrapper);
        List<ShopWalletTransactionVo> voList = new ArrayList<>();
        if (CollectionUtils.isNotEmpty(iPage.getRecords())) {
            for (ShopWalletTransaction record : iPage.getRecords()) {
                ShopWalletTransactionVo vo = new ShopWalletTransactionVo();
                BeanUtils.copyProperties(record, vo);

                voList.add(vo);
            }
        }

        IPage<ShopWalletTransactionVo> voIPage = PageUtil.copyPage(iPage, voList);
        return voIPage;
    }

    @Override
    public ShopWalletTransactionVo info(ShopWalletTransactionInfoBo shopWalletTransactionInfoBo) {
        ShopWalletTransaction shopWalletTransaction = iShopWalletTransactionService.getById(shopWalletTransactionInfoBo.getId());
        if (Objects.isNull(shopWalletTransaction)) {
            throw new BizException("信息不存在");
        }

        ShopWalletTransactionVo vo = new ShopWalletTransactionVo();
        BeanUtils.copyProperties(shopWalletTransaction, vo);
        return vo;
    }

    @Override
    public void updateInfo(ShopWalletTransactionUpdateBo shopWalletTransactionUpdateBo) {
        ShopWalletTransaction shopWalletTransaction = new ShopWalletTransaction();
        BeanUtils.copyProperties(shopWalletTransactionUpdateBo, shopWalletTransaction);

        iShopWalletTransactionService.updateById(shopWalletTransaction);
    }

    @Override
    public void delete(ShopWalletTransactionInfoBo shopWalletTransactionInfoBo) {
        iShopWalletTransactionService.removeById(shopWalletTransactionInfoBo.getId());
    }
}
