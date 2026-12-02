package com.sqx.app.hairdresserItem.db.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.app.hairdresserItem.domain.bo.HairdresserItemPageBo;
import com.sqx.app.hairdresserItem.domain.entity.HairdresserItem;
import com.sqx.app.hairdresserItem.db.mapper.HairdresserItemMapper;
import com.sqx.app.hairdresserItem.db.service.IHairdresserItemService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sqx.app.hairdresserItem.domain.vo.HairdresserItemVo;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Collections;
import java.util.List;

/**
 * <p>
 * 发型师服务项目 服务实现类
 * </p>
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-06-27 09:48:24
 */
@Service
public class IHairdresserItemServiceImpl extends ServiceImpl<HairdresserItemMapper, HairdresserItem> implements IHairdresserItemService {

    @Resource
    private HairdresserItemMapper hairdresserItemMapper;

    @Override
    public IPage<HairdresserItemVo> pageInfo(Page<HairdresserItem> initPage, HairdresserItemPageBo hairdresserItemPageBo) {
        return hairdresserItemMapper.pageInfo(initPage, hairdresserItemPageBo);
    }

    @Override
    public HairdresserItemVo info(Long id) {
        return hairdresserItemMapper.info(id);
    }

    @Override
    public HairdresserItemVo hairdresserItem(Long hairdresserId, Long itemId) {
        return hairdresserItemMapper.hairdresserItem(hairdresserId, itemId);
    }

    @Override
    public List<HairdresserItemVo> hairdresserItemList(Long hairdresserId) {
        return this.baseMapper.hairdresserItemList(hairdresserId);
    }
}
