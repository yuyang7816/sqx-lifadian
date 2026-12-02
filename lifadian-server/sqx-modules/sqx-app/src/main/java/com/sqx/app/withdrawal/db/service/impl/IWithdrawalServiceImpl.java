package com.sqx.app.withdrawal.db.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sqx.app.withdrawal.db.mapper.WithdrawalMapper;
import com.sqx.app.withdrawal.db.service.IWithdrawalService;
import com.sqx.app.withdrawal.domain.bo.WithdrawalPageBo;
import com.sqx.app.withdrawal.domain.entity.Withdrawal;
import com.sqx.app.withdrawal.domain.vo.WithdrawalVo;
import org.springframework.stereotype.Service;

/**
 * <p>
 *  服务实现类
 * </p>
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-06-20 14:34:30
 */
@Service
public class IWithdrawalServiceImpl extends ServiceImpl<WithdrawalMapper, Withdrawal> implements IWithdrawalService {

    @Override
    public IPage<WithdrawalVo> pageInfo(Page<Withdrawal> initPage, WithdrawalPageBo withdrawalPageBo) {
        return this.baseMapper.pageInfo(initPage, withdrawalPageBo);
    }
}
