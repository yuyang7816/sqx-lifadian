package com.sqx.app.hairdresserItem.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.app.hairdresser.domain.vo.HairdresserVo;
import com.sqx.app.hairdresserItem.domain.bo.*;
import com.sqx.app.hairdresserItem.domain.vo.HairdresserItemVo;
import com.sqx.app.hairdresserItem.db.service.IHairdresserItemService;
import com.sqx.app.hairdresserItem.domain.entity.HairdresserItem;
import com.sqx.app.hairdresserItem.service.HairdresserItemService;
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
 * 发型师服务项目 服务实现类
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-06-27 09:48:24
 */
@Service
public class HairdresserItemServiceImpl implements HairdresserItemService {

    @Resource
    private IHairdresserItemService iHairdresserItemService;

    @Override
    public void saveInfo(HairdresserItemSaveBo hairdresserItemSaveBo) {
        HairdresserItem hairdresserItem = new HairdresserItem();
        BeanUtils.copyProperties(hairdresserItemSaveBo, hairdresserItem);

        iHairdresserItemService.save(hairdresserItem);
    }

    @Override
    public IPage<HairdresserItemVo> pageInfo(HairdresserItemPageBo hairdresserItemPageBo) {
        Page<HairdresserItem> initPage = PageUtil.initPage(hairdresserItemPageBo.getPage(), hairdresserItemPageBo.getLimit());

        IPage<HairdresserItemVo> voIPage = iHairdresserItemService.pageInfo(initPage, hairdresserItemPageBo);
        return voIPage;
    }

    @Override
    public HairdresserItemVo info(HairdresserItemInfoBo hairdresserItemInfoBo) {
        HairdresserItemVo vo = iHairdresserItemService.info(hairdresserItemInfoBo.getId());
        if (Objects.isNull(vo)) {
            throw new BizException("信息不存在");
        }

        return vo;
    }

    @Override
    public void updateInfo(HairdresserItemUpdateBo hairdresserItemUpdateBo) {
        HairdresserItem hairdresserItem = new HairdresserItem();
        BeanUtils.copyProperties(hairdresserItemUpdateBo, hairdresserItem);

        iHairdresserItemService.updateById(hairdresserItem);
    }

    @Override
    public void delete(HairdresserItemInfoBo hairdresserItemInfoBo) {
        iHairdresserItemService.removeById(hairdresserItemInfoBo.getId());
    }

    @Override
    public HairdresserItemVo hairdresserItem(HairdresserItemBo hairdresserItemBo) {
        HairdresserItemVo vo = iHairdresserItemService.hairdresserItem(hairdresserItemBo.getHairdresserId(), hairdresserItemBo.getItemId());
        if (Objects.isNull(vo)) {
            throw new BizException("信息不存在");
        }

        return vo;
    }

    @Override
    public List<HairdresserItemVo> hairdresserItemList(Long hairdresserId) {
        return iHairdresserItemService.hairdresserItemList(hairdresserId);
    }
}
