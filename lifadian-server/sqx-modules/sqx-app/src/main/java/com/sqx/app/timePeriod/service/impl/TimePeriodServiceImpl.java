package com.sqx.app.timePeriod.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.app.timePeriod.domain.vo.TimePeriodVo;
import com.sqx.app.timePeriod.db.service.ITimePeriodService;
import com.sqx.app.timePeriod.domain.bo.TimePeriodInfoBo;
import com.sqx.app.timePeriod.domain.bo.TimePeriodPageBo;
import com.sqx.app.timePeriod.domain.bo.TimePeriodSaveBo;
import com.sqx.app.timePeriod.domain.bo.TimePeriodUpdateBo;
import com.sqx.app.timePeriod.domain.entity.TimePeriod;
import com.sqx.app.timePeriod.service.TimePeriodService;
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
 * 预约时间段 服务实现类
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-06-30 10:10:28
 */
@Service
public class TimePeriodServiceImpl implements TimePeriodService {

    @Resource
    private ITimePeriodService iTimePeriodService;

    @Override
    public void saveInfo(TimePeriodSaveBo timePeriodSaveBo) {
        TimePeriod timePeriod = new TimePeriod();
        BeanUtils.copyProperties(timePeriodSaveBo, timePeriod);

        iTimePeriodService.save(timePeriod);
    }

    @Override
    public IPage<TimePeriodVo> pageInfo(TimePeriodPageBo timePeriodPageBo) {
        Page<TimePeriod> initPage = PageUtil.initPage(timePeriodPageBo.getPage(), timePeriodPageBo.getLimit());

        QueryWrapper<TimePeriod> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .orderByAsc(TimePeriod::getEndTime);

        IPage<TimePeriod> iPage = iTimePeriodService.page(initPage, queryWrapper);
        List<TimePeriodVo> voList = new ArrayList<>();
        if (CollectionUtils.isNotEmpty(iPage.getRecords())) {
            for (TimePeriod record : iPage.getRecords()) {
                TimePeriodVo vo = new TimePeriodVo();
                BeanUtils.copyProperties(record, vo);

                voList.add(vo);
            }
        }

        IPage<TimePeriodVo> voIPage = PageUtil.copyPage(iPage, voList);
        return voIPage;
    }

    @Override
    public TimePeriodVo info(TimePeriodInfoBo timePeriodInfoBo) {
        TimePeriod timePeriod = iTimePeriodService.getById(timePeriodInfoBo.getId());
        if (Objects.isNull(timePeriod)) {
            throw new BizException("信息不存在");
        }

        TimePeriodVo vo = new TimePeriodVo();
        BeanUtils.copyProperties(timePeriod, vo);
        return vo;
    }

    @Override
    public void updateInfo(TimePeriodUpdateBo timePeriodUpdateBo) {
        TimePeriod timePeriod = new TimePeriod();
        BeanUtils.copyProperties(timePeriodUpdateBo, timePeriod);

        iTimePeriodService.updateById(timePeriod);
    }

    @Override
    public void delete(TimePeriodInfoBo timePeriodInfoBo) {
        iTimePeriodService.removeById(timePeriodInfoBo.getId());
    }
}
