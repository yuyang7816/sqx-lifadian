package com.sqx.app.wallet.db.mapper;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.app.statistics.domain.PayDetailsPageBo;
import com.sqx.app.statistics.domain.PayDetailsVo;
import com.sqx.app.wallet.domain.entity.PayDetails;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;

/**
 * <p>
 * 用户支付详情 Mapper 接口
 * </p>
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-06-30 14:11:04
 */
public interface PayDetailsMapper extends BaseMapper<PayDetails> {

    IPage<PayDetailsVo> pageInfo(Page<PayDetails> initPage, @Param("param") PayDetailsPageBo payDetailsPageBo);
}
