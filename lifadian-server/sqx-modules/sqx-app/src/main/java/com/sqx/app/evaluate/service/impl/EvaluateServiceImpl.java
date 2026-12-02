package com.sqx.app.evaluate.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.app.evaluate.db.mapper.EvaluateMapper;
import com.sqx.app.evaluate.domain.vo.EvaluateVo;
import com.sqx.app.evaluate.db.service.IEvaluateService;
import com.sqx.app.evaluate.domain.bo.EvaluateInfoBo;
import com.sqx.app.evaluate.domain.bo.EvaluatePageBo;
import com.sqx.app.evaluate.domain.bo.EvaluateSaveBo;
import com.sqx.app.evaluate.domain.bo.EvaluateUpdateBo;
import com.sqx.app.evaluate.domain.entity.Evaluate;
import com.sqx.app.evaluate.service.EvaluateService;
import com.sqx.common.core.exception.BizException;
import com.sqx.common.mybatis.utils.PageUtil;
import com.sqx.common.shiro.utils.UserContextHolder;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * 评价 服务实现类
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-07-09 19:14:16
 */
@Service
public class EvaluateServiceImpl implements EvaluateService {

    @Resource
    private IEvaluateService iEvaluateService;
    @Resource
    private EvaluateMapper evaluateMapper;

    @Override
    public void saveInfo(EvaluateSaveBo evaluateSaveBo) {
        Evaluate evaluate = new Evaluate();
        BeanUtils.copyProperties(evaluateSaveBo, evaluate);
        evaluate.setUserId(UserContextHolder.getAppUserId());

        iEvaluateService.save(evaluate);
    }

    @Override
    public IPage<EvaluateVo> pageInfo(EvaluatePageBo evaluatePageBo) {
        Page<Evaluate> initPage = PageUtil.initPage(evaluatePageBo.getPage(), evaluatePageBo.getLimit());

        IPage<EvaluateVo> voIPage = evaluateMapper.page(initPage, evaluatePageBo);
        return voIPage;
    }

    @Override
    public EvaluateVo info(EvaluateInfoBo evaluateInfoBo) {
        Evaluate evaluate = iEvaluateService.getById(evaluateInfoBo.getId());
        if (Objects.isNull(evaluate)) {
            throw new BizException("信息不存在");
        }

        EvaluateVo vo = new EvaluateVo();
        BeanUtils.copyProperties(evaluate, vo);
        return vo;
    }

    @Override
    public void updateInfo(EvaluateUpdateBo evaluateUpdateBo) {
        Evaluate evaluate = new Evaluate();
        BeanUtils.copyProperties(evaluateUpdateBo, evaluate);

        iEvaluateService.updateById(evaluate);
    }

    @Override
    public void delete(EvaluateInfoBo evaluateInfoBo) {
        iEvaluateService.removeById(evaluateInfoBo.getId());
    }
}
