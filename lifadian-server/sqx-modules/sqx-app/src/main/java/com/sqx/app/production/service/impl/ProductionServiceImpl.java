package com.sqx.app.production.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.app.production.domain.vo.ProductionVo;
import com.sqx.app.production.db.service.IProductionService;
import com.sqx.app.production.domain.bo.ProductionInfoBo;
import com.sqx.app.production.domain.bo.ProductionPageBo;
import com.sqx.app.production.domain.bo.ProductionSaveBo;
import com.sqx.app.production.domain.bo.ProductionUpdateBo;
import com.sqx.app.production.domain.entity.Production;
import com.sqx.app.production.service.ProductionService;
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
 * 作品 服务实现类
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-06-26 16:06:51
 */
@Service
public class ProductionServiceImpl implements ProductionService {

    @Resource
    private IProductionService iProductionService;

    @Override
    public void saveInfo(ProductionSaveBo productionSaveBo) {
        Production production = new Production();
        BeanUtils.copyProperties(productionSaveBo, production);

        iProductionService.save(production);
    }

    @Override
    public IPage<ProductionVo> pageInfo(ProductionPageBo productionPageBo) {
        Page<Production> initPage = PageUtil.initPage(productionPageBo.getPage(), productionPageBo.getLimit());

        QueryWrapper<Production> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .eq(Objects.nonNull(productionPageBo.getHairdresserId()), Production::getHairdresserId, productionPageBo.getHairdresserId())
                .orderByDesc(Production::getCreateTime);

        IPage<Production> iPage = iProductionService.page(initPage, queryWrapper);
        List<ProductionVo> voList = new ArrayList<>();
        if (CollectionUtils.isNotEmpty(iPage.getRecords())) {
            for (Production record : iPage.getRecords()) {
                ProductionVo vo = new ProductionVo();
                BeanUtils.copyProperties(record, vo);

                voList.add(vo);
            }
        }

        IPage<ProductionVo> voIPage = PageUtil.copyPage(iPage, voList);
        return voIPage;
    }

    @Override
    public ProductionVo info(ProductionInfoBo productionInfoBo) {
        Production production = iProductionService.getById(productionInfoBo.getId());
        if (Objects.isNull(production)) {
            throw new BizException("信息不存在");
        }

        ProductionVo vo = new ProductionVo();
        BeanUtils.copyProperties(production, vo);
        return vo;
    }

    @Override
    public void updateInfo(ProductionUpdateBo productionUpdateBo) {
        Production production = new Production();
        BeanUtils.copyProperties(productionUpdateBo, production);

        iProductionService.updateById(production);
    }

    @Override
    public void delete(ProductionInfoBo productionInfoBo) {
        iProductionService.removeById(productionInfoBo.getId());
    }
}
