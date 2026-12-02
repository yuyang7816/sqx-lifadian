package com.sqx.app.wallet.db.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.app.statistics.domain.PayDetailsPageBo;
import com.sqx.app.statistics.domain.PayDetailsVo;
import com.sqx.app.wallet.domain.entity.PayDetails;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * <p>
 * 用户支付详情 服务类
 * </p>
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-06-30 14:11:04
 */
public interface IPayDetailsService extends IService<PayDetails> {

    IPage<PayDetailsVo> pageInfo(Page<PayDetails> initPage, PayDetailsPageBo payDetailsPageBo);
}
