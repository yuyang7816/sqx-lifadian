package com.sqx.app.vip.info.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.app.vip.info.domain.vo.VipInfoVo;
import com.sqx.app.vip.info.db.service.IVipInfoService;
import com.sqx.app.vip.info.domain.bo.VipInfoInfoBo;
import com.sqx.app.vip.info.domain.bo.VipInfoPageBo;
import com.sqx.app.vip.info.domain.bo.VipInfoSaveBo;
import com.sqx.app.vip.info.domain.bo.VipInfoUpdateBo;
import com.sqx.app.vip.info.domain.entity.VipInfo;
import com.sqx.app.vip.info.service.VipInfoService;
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
 * 会员信息 服务实现类
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-07-08 11:19:32
 */
@Service
public class VipInfoServiceImpl implements VipInfoService {

    @Resource
    private IVipInfoService iVipInfoService;

    @Override
    public void saveInfo(VipInfoSaveBo vipInfoSaveBo) {
        VipInfo vipInfo = new VipInfo();
        BeanUtils.copyProperties(vipInfoSaveBo, vipInfo);

        iVipInfoService.save(vipInfo);
    }

    @Override
    public IPage<VipInfoVo> pageInfo(VipInfoPageBo vipInfoPageBo) {
        Page<VipInfo> initPage = PageUtil.initPage(vipInfoPageBo.getPage(), vipInfoPageBo.getLimit());

        QueryWrapper<VipInfo> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .orderByDesc(VipInfo::getCreateTime);

        IPage<VipInfo> iPage = iVipInfoService.page(initPage, queryWrapper);
        List<VipInfoVo> voList = new ArrayList<>();
        if (CollectionUtils.isNotEmpty(iPage.getRecords())) {
            for (VipInfo record : iPage.getRecords()) {
                VipInfoVo vo = new VipInfoVo();
                BeanUtils.copyProperties(record, vo);

                voList.add(vo);
            }
        }

        IPage<VipInfoVo> voIPage = PageUtil.copyPage(iPage, voList);
        return voIPage;
    }

    @Override
    public VipInfoVo info(VipInfoInfoBo vipInfoInfoBo) {
        VipInfo vipInfo = iVipInfoService.getById(vipInfoInfoBo.getId());
        if (Objects.isNull(vipInfo)) {
            throw new BizException("信息不存在");
        }

        VipInfoVo vo = new VipInfoVo();
        BeanUtils.copyProperties(vipInfo, vo);
        return vo;
    }

    @Override
    public void updateInfo(VipInfoUpdateBo vipInfoUpdateBo) {
        VipInfo vipInfo = new VipInfo();
        BeanUtils.copyProperties(vipInfoUpdateBo, vipInfo);

        iVipInfoService.updateById(vipInfo);
    }

    @Override
    public void delete(VipInfoInfoBo vipInfoInfoBo) {
        iVipInfoService.removeById(vipInfoInfoBo.getId());
    }

    @Override
    public List<VipInfoVo> listInfo() {
        List<VipInfo> vipInfoList = iVipInfoService.list();
        if (CollectionUtils.isEmpty(vipInfoList)) {
            return Collections.emptyList();
        }

        List<VipInfoVo> voList = new ArrayList<>();
        for (VipInfo vipInfo : vipInfoList) {
            VipInfoVo vo = new VipInfoVo();
            BeanUtils.copyProperties(vipInfo, vo);

            voList.add(vo);
        }

        return voList;
    }
}
