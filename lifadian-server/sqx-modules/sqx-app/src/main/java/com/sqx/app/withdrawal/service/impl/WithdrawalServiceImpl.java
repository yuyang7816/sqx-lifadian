package com.sqx.app.withdrawal.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.app.base.utils.SysConfigUtil;
import com.sqx.app.shop.db.service.IShopInfoService;
import com.sqx.app.transaction.db.service.IShopWalletTransactionService;
import com.sqx.app.wallet.db.mapper.UserMoneyDao;
import com.sqx.app.wallet.db.mapper.UserMoneyDetailsDao;
import com.sqx.app.wallet.domain.entity.UserMoney;
import com.sqx.app.wallet.domain.entity.UserMoneyDetails;
import com.sqx.app.withdrawal.db.service.IWithdrawalAccountService;
import com.sqx.app.withdrawal.db.service.IWithdrawalService;
import com.sqx.app.withdrawal.domain.bo.*;
import com.sqx.app.withdrawal.domain.entity.Withdrawal;
import com.sqx.app.withdrawal.domain.entity.WithdrawalAccount;
import com.sqx.app.withdrawal.domain.vo.WithdrawalVo;
import com.sqx.app.withdrawal.service.WithdrawalService;
import com.sqx.common.core.exception.BizException;
import com.sqx.common.mybatis.utils.PageUtil;
import com.sqx.common.shiro.utils.UserContextHolder;
import com.sqx.domain.db.entity.UserEntity;
import com.sqx.domain.db.service.IUserService;
import org.apache.commons.codec.digest.DigestUtils;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * 服务实现类
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-06-20 14:34:30
 */
@Service
public class WithdrawalServiceImpl implements WithdrawalService {

    @Resource
    private IWithdrawalService iWithdrawalService;
    @Resource
    private UserMoneyDao userMoneyDao;
    @Resource
    private UserMoneyDetailsDao userMoneyDetailsDao;
    @Resource
    private IWithdrawalAccountService iWithdrawalAccountService;
    @Resource
    private IUserService iUserService;
    @Resource
    private IShopInfoService iShopInfoService;
    @Resource
    private IShopWalletTransactionService iShopWalletTransactionService;

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void saveInfo(WithdrawalSaveBo withdrawalSaveBo) {
        Withdrawal withdrawal = new Withdrawal();
        BeanUtils.copyProperties(withdrawalSaveBo, withdrawal);
        withdrawal.setState(0);
        withdrawal.setUserId(UserContextHolder.getAppUserId());

        // 计算手续费
        String serviceFeeRate = SysConfigUtil.getConfigValue("service_fee_rate");
        BigDecimal serviceFee = withdrawalSaveBo.getAmount().multiply(new BigDecimal(serviceFeeRate));
        withdrawal.setServiceFee(serviceFee);

        // 实际到账金额
        BigDecimal outAmount = withdrawal.getAmount().subtract(serviceFee);
        withdrawal.setOutAmount(outAmount);

        iWithdrawalService.save(withdrawal);

        if (1 == withdrawalSaveBo.getUserType()) {
            // 扣除用户钱包金额
            decrUserMoney(withdrawal.getUserId(), withdrawal.getAmount());

            // 记录用户钱包记录
            saveUserMoneyDetails(withdrawal.getAmount());
        }

        if (2 == withdrawalSaveBo.getUserType()) {
            iShopInfoService.decrAmount(withdrawal.getShopId(), withdrawal.getAmount());

            iShopWalletTransactionService.withdraw(withdrawal.getShopId(), withdrawal.getAmount());
        }
    }

    @Override
    public IPage<WithdrawalVo> pageInfo(WithdrawalPageBo withdrawalPageBo) {
        Page<Withdrawal> initPage = PageUtil.initPage(withdrawalPageBo.getPage(), withdrawalPageBo.getLimit());

        IPage<WithdrawalVo> voIPage = iWithdrawalService.pageInfo(initPage, withdrawalPageBo);
        return voIPage;
    }

    @Override
    public WithdrawalVo info(WithdrawalInfoBo withdrawalInfoBo) {
        Withdrawal withdrawal = iWithdrawalService.getById(withdrawalInfoBo.getId());
        if (Objects.isNull(withdrawal)) {
            throw new BizException("信息不存在");
        }

        WithdrawalVo vo = new WithdrawalVo();
        BeanUtils.copyProperties(withdrawal, vo);
        return vo;
    }

    @Override
    public void updateInfo(WithdrawalUpdateBo withdrawalUpdateBo) {
        Withdrawal withdrawal = new Withdrawal();
        BeanUtils.copyProperties(withdrawalUpdateBo, withdrawal);

        iWithdrawalService.updateById(withdrawal);
    }

    @Override
    public void delete(WithdrawalInfoBo withdrawalInfoBo) {
        iWithdrawalService.removeById(withdrawalInfoBo.getId());
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void confirm(WithdrawalConfirmBo withdrawalConfirmBo) {
        Withdrawal withdrawal = iWithdrawalService.getById(withdrawalConfirmBo.getId());
        if (Objects.isNull(withdrawal)) {
            throw new BizException("用户提现申请不存在");
        }

        if (-1 == withdrawalConfirmBo.getState()) {
            // 拒绝提现
            // 1. 更新提现记录状态
            iWithdrawalService.update(new Withdrawal(), new LambdaUpdateWrapper<Withdrawal>()
                    .eq(Withdrawal::getId, withdrawalConfirmBo.getId())
                    .set(Withdrawal::getState, withdrawalConfirmBo.getState())
                    .set(Withdrawal::getRefund, withdrawalConfirmBo.getRefund())
            );

            // 2. 添加用户新增的钱
            userMoneyDao.incr(withdrawal.getUserId(), withdrawal.getAmount());
        }

        if (1 == withdrawalConfirmBo.getState()) {
            // 更改转账记录
            updateWithdrawal(withdrawalConfirmBo.getId());
        }
    }

    @Transactional(rollbackFor = Exception.class)
    public void updateWithdrawal(Long withdrawalId) {
        UpdateWrapper<Withdrawal> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda()
                .eq(Withdrawal::getId, withdrawalId)
                .set(Withdrawal::getState, 1)
                .set(Withdrawal::getOutTime, LocalDateTime.now());

        iWithdrawalService.update(new Withdrawal(), updateWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    public void saveUserMoneyDetails(BigDecimal amount) {
        UserMoneyDetails userMoneyDetails = new UserMoneyDetails();
        userMoneyDetails.setUserId(UserContextHolder.getAppUserId());
        userMoneyDetails.setTitle("提现");
        userMoneyDetails.setContent(String.format("提现【%s】元", amount));
        userMoneyDetails.setMoney(amount);
        userMoneyDetails.setClassify(4);
        userMoneyDetails.setType(2);
        userMoneyDetails.setState(2);
        userMoneyDetailsDao.insert(userMoneyDetails);
    }

    @Transactional(rollbackFor = Exception.class)
    public void decrUserMoney(Long userId, BigDecimal amount) {
        userMoneyDao.decr(userId, amount);
    }
}
