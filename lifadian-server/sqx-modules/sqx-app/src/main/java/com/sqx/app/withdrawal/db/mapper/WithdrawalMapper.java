package com.sqx.app.withdrawal.db.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.app.withdrawal.domain.bo.WithdrawalPageBo;
import com.sqx.app.withdrawal.domain.entity.Withdrawal;
import com.sqx.app.withdrawal.domain.vo.WithdrawalVo;
import org.apache.ibatis.annotations.Param;

/**
 * <p>
 *  Mapper 接口
 * </p>
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-06-20 14:34:30
 */
public interface WithdrawalMapper extends BaseMapper<Withdrawal> {

    IPage<WithdrawalVo> pageInfo(Page<Withdrawal> initPage, @Param("param") WithdrawalPageBo withdrawalPageBo);
}
