package com.sqx.app.evaluate.db.mapper;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.app.evaluate.domain.bo.EvaluatePageBo;
import com.sqx.app.evaluate.domain.entity.Evaluate;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.sqx.app.evaluate.domain.vo.EvaluateVo;
import org.apache.ibatis.annotations.Param;

/**
 * <p>
 * 评价 Mapper 接口
 * </p>
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-07-09 19:14:16
 */
public interface EvaluateMapper extends BaseMapper<Evaluate> {

    IPage<EvaluateVo> page(Page<Evaluate> initPage, @Param("param") EvaluatePageBo evaluatePageBo);
}
