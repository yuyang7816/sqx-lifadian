package com.sqx.app.wallet.db.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.app.statistics.domain.PayDetailsPageBo;
import com.sqx.app.statistics.domain.PayDetailsVo;
import com.sqx.app.wallet.domain.entity.PayDetails;
import com.sqx.app.wallet.db.mapper.PayDetailsMapper;
import com.sqx.app.wallet.db.service.IPayDetailsService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 用户支付详情 服务实现类
 * </p>
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-06-30 14:11:04
 */
@Service
public class IPayDetailsServiceImpl extends ServiceImpl<PayDetailsMapper, PayDetails> implements IPayDetailsService {

    @Override
    public IPage<PayDetailsVo> pageInfo(Page<PayDetails> initPage, PayDetailsPageBo payDetailsPageBo) {
        return this.baseMapper.pageInfo(initPage, payDetailsPageBo);
    }
}
