package com.sqx.app.vip.equity.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.app.vip.equity.domain.vo.VipEquityVo;
import com.sqx.app.vip.equity.db.service.IVipEquityService;
import com.sqx.app.vip.equity.domain.bo.VipEquityInfoBo;
import com.sqx.app.vip.equity.domain.bo.VipEquityPageBo;
import com.sqx.app.vip.equity.domain.bo.VipEquitySaveBo;
import com.sqx.app.vip.equity.domain.bo.VipEquityUpdateBo;
import com.sqx.app.vip.equity.domain.entity.VipEquity;
import com.sqx.app.vip.equity.service.VipEquityService;
import com.sqx.common.core.exception.BizException;
import com.sqx.common.mybatis.utils.PageUtil;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * 会员权益 服务实现类
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-07-08 11:24:38
 */
@Service
public class VipEquityServiceImpl implements VipEquityService {

    @Resource
    private IVipEquityService iVipEquityService;

    @Override
    public void saveInfo(VipEquitySaveBo vipEquitySaveBo) {
        VipEquity vipEquity = new VipEquity();
        BeanUtils.copyProperties(vipEquitySaveBo, vipEquity);

        iVipEquityService.save(vipEquity);
    }

    @Override
    public IPage<VipEquityVo> pageInfo(VipEquityPageBo vipEquityPageBo) {
        Page<VipEquity> initPage = PageUtil.initPage(vipEquityPageBo.getPage(), vipEquityPageBo.getLimit());

        QueryWrapper<VipEquity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .orderByDesc(VipEquity::getCreateTime);

        IPage<VipEquity> iPage = iVipEquityService.page(initPage, queryWrapper);
        List<VipEquityVo> voList = new ArrayList<>();
        if (CollectionUtils.isNotEmpty(iPage.getRecords())) {
            for (VipEquity record : iPage.getRecords()) {
                VipEquityVo vo = new VipEquityVo();
                BeanUtils.copyProperties(record, vo);

                voList.add(vo);
            }
        }

        IPage<VipEquityVo> voIPage = PageUtil.copyPage(iPage, voList);
        return voIPage;
    }

    @Override
    public VipEquityVo info(VipEquityInfoBo vipEquityInfoBo) {
        VipEquity vipEquity = iVipEquityService.getById(vipEquityInfoBo.getId());
        if (Objects.isNull(vipEquity)) {
            throw new BizException("信息不存在");
        }

        VipEquityVo vo = new VipEquityVo();
        BeanUtils.copyProperties(vipEquity, vo);
        return vo;
    }

    @Override
    public void updateInfo(VipEquityUpdateBo vipEquityUpdateBo) {
        VipEquity vipEquity = new VipEquity();
        BeanUtils.copyProperties(vipEquityUpdateBo, vipEquity);

        iVipEquityService.updateById(vipEquity);
    }

    @Override
    public void delete(VipEquityInfoBo vipEquityInfoBo) {
        iVipEquityService.removeById(vipEquityInfoBo.getId());
    }

    @Override
    public List<VipEquityVo> listInfo() {
        List<VipEquity> vipEquityList = iVipEquityService.list();
        if (CollectionUtils.isEmpty(vipEquityList)) {
            return Collections.emptyList();
        }

        List<VipEquityVo> voList = new ArrayList<>();
        for (VipEquity vipEquity : vipEquityList) {
            VipEquityVo vo = new VipEquityVo();
            BeanUtils.copyProperties(vipEquity, vo);

            voList.add(vo);
        }

        return voList;
    }
}
