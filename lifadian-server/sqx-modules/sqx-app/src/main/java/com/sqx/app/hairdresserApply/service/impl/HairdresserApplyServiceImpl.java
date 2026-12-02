package com.sqx.app.hairdresserApply.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.app.hairdresser.db.service.IHairdresserService;
import com.sqx.app.hairdresser.domain.entity.Hairdresser;
import com.sqx.app.hairdresserApply.domain.bo.*;
import com.sqx.app.hairdresserApply.domain.vo.HairdresserApplyVo;
import com.sqx.app.hairdresserApply.db.service.IHairdresserApplyService;
import com.sqx.app.hairdresserApply.domain.entity.HairdresserApply;
import com.sqx.app.hairdresserApply.service.HairdresserApplyService;
import com.sqx.common.core.exception.BizException;
import com.sqx.common.mybatis.utils.PageUtil;
import com.sqx.common.shiro.utils.UserContextHolder;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * 发型师申请 服务实现类
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-09-15 16:11:45
 */
@Service
public class HairdresserApplyServiceImpl implements HairdresserApplyService {

    @Resource
    private IHairdresserApplyService iHairdresserApplyService;
    @Resource
    private IHairdresserService iHairdresserService;

    @Override
    public void saveInfo(HairdresserApplySaveBo hairdresserApplySaveBo) {
        if (checkExistsByUserId(UserContextHolder.getAppUserId())) {
            throw new BizException("您已提交过申请");
        }

        HairdresserApply hairdresserApply = new HairdresserApply();
        BeanUtils.copyProperties(hairdresserApplySaveBo, hairdresserApply);
        hairdresserApply.setStatus(1);

        iHairdresserApplyService.save(hairdresserApply);
    }

    private boolean checkExistsByUserId(Long userId) {
        LambdaQueryWrapper<HairdresserApply> queryWrapper = new LambdaQueryWrapper<HairdresserApply>().eq(HairdresserApply::getUserId, userId);
        return iHairdresserApplyService.exists(queryWrapper);
    }

    @Override
    public IPage<HairdresserApplyVo> pageInfo(HairdresserApplyPageBo hairdresserApplyPageBo) {
        Page<HairdresserApply> initPage = PageUtil.initPage(hairdresserApplyPageBo.getPage(), hairdresserApplyPageBo.getLimit());

        QueryWrapper<HairdresserApply> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .like(StringUtils.isNotBlank(hairdresserApplyPageBo.getName()), HairdresserApply::getName, hairdresserApplyPageBo.getName())
                .like(StringUtils.isNotBlank(hairdresserApplyPageBo.getPhone()), HairdresserApply::getPhone, hairdresserApplyPageBo.getPhone())
                .eq(Objects.nonNull(hairdresserApplyPageBo.getWorkYear()), HairdresserApply::getPhone, hairdresserApplyPageBo.getPhone())
                .eq(Objects.nonNull(hairdresserApplyPageBo.getStatus()), HairdresserApply::getStatus, hairdresserApplyPageBo.getStatus())
                .orderByDesc(HairdresserApply::getCreateTime);

        IPage<HairdresserApply> iPage = iHairdresserApplyService.page(initPage, queryWrapper);
        List<HairdresserApplyVo> voList = new ArrayList<>();
        if (CollectionUtils.isNotEmpty(iPage.getRecords())) {
            for (HairdresserApply record : iPage.getRecords()) {
                HairdresserApplyVo vo = new HairdresserApplyVo();
                BeanUtils.copyProperties(record, vo);

                voList.add(vo);
            }
        }

        IPage<HairdresserApplyVo> voIPage = PageUtil.copyPage(iPage, voList);
        return voIPage;
    }

    @Override
    public HairdresserApplyVo info(HairdresserApplyInfoBo hairdresserApplyInfoBo) {
        HairdresserApply hairdresserApply = iHairdresserApplyService.getById(hairdresserApplyInfoBo.getId());
        if (Objects.isNull(hairdresserApply)) {
            throw new BizException("信息不存在");
        }

        HairdresserApplyVo vo = new HairdresserApplyVo();
        BeanUtils.copyProperties(hairdresserApply, vo);
        return vo;
    }

    @Override
    public void updateInfo(HairdresserApplyUpdateBo hairdresserApplyUpdateBo) {
        HairdresserApply hairdresserApply = new HairdresserApply();
        BeanUtils.copyProperties(hairdresserApplyUpdateBo, hairdresserApply);

        iHairdresserApplyService.updateById(hairdresserApply);
    }

    @Override
    public void delete(HairdresserApplyInfoBo hairdresserApplyInfoBo) {
        iHairdresserApplyService.removeById(hairdresserApplyInfoBo.getId());
    }

    @Override
    public void updateStatus(HairdresserApplyUpdateStatusBo hairdresserApplyUpdateStatusBo) {
        HairdresserApply hairdresserApply = iHairdresserApplyService.getById(hairdresserApplyUpdateStatusBo.getId());
        if (Objects.isNull(hairdresserApply)) {
            throw new BizException("理发师申请信息不存在");
        }

        iHairdresserApplyService.update(new HairdresserApply(), new LambdaUpdateWrapper<HairdresserApply>()
                .eq(HairdresserApply::getId, hairdresserApplyUpdateStatusBo.getId())
                .set(HairdresserApply::getStatus, hairdresserApplyUpdateStatusBo.getStatus())
        );

        if (2 == hairdresserApplyUpdateStatusBo.getStatus()) {
            Hairdresser hairdresser = new Hairdresser();
            hairdresser.setUserId(hairdresserApply.getUserId());
            hairdresser.setPhone(hairdresserApply.getPhone());
            hairdresser.setImg(hairdresserApply.getPic());
            hairdresser.setName(hairdresserApply.getName());
            hairdresser.setDescription(hairdresserApply.getDescription());
            hairdresser.setStatus(0);

            iHairdresserService.save(hairdresser);
        }
    }

    @Override
    public HairdresserApply my() {
        HairdresserApply hairdresserApply = iHairdresserApplyService.getOne(new LambdaQueryWrapper<HairdresserApply>()
                .eq(HairdresserApply::getUserId, UserContextHolder.getAppUserId())
        );

        return hairdresserApply;
    }
}
