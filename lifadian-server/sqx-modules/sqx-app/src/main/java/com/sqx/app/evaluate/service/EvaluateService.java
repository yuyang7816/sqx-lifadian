package com.sqx.app.evaluate.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.app.evaluate.domain.bo.EvaluateInfoBo;
import com.sqx.app.evaluate.domain.bo.EvaluatePageBo;
import com.sqx.app.evaluate.domain.bo.EvaluateSaveBo;
import com.sqx.app.evaluate.domain.bo.EvaluateUpdateBo;
import com.sqx.app.evaluate.domain.vo.EvaluateVo;

/**
 * 评价 服务类
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-07-09 19:14:16
 */
public interface EvaluateService {

    void saveInfo(EvaluateSaveBo evaluateSaveBo);

    IPage<EvaluateVo> pageInfo(EvaluatePageBo evaluatePageBo);

    EvaluateVo info(EvaluateInfoBo evaluateInfoBo);

    void updateInfo(EvaluateUpdateBo evaluateUpdateBo);

    void delete(EvaluateInfoBo evaluateInfoBo);
}
