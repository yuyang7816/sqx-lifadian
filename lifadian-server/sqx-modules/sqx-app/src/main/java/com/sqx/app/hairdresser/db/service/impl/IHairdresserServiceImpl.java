package com.sqx.app.hairdresser.db.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.app.hairdresser.domain.bo.HairdresserPageBo;
import com.sqx.app.hairdresser.domain.entity.Hairdresser;
import com.sqx.app.hairdresser.db.mapper.HairdresserMapper;
import com.sqx.app.hairdresser.db.service.IHairdresserService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sqx.app.hairdresser.domain.vo.HairdresserVo;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 发型师信息 服务实现类
 * </p>
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-06-26 15:54:46
 */
@Service
public class IHairdresserServiceImpl extends ServiceImpl<HairdresserMapper, Hairdresser> implements IHairdresserService {

    @Override
    public IPage<HairdresserVo> pageInfo(Page<Hairdresser> initPage, HairdresserPageBo hairdresserPageBo) {
        return this.baseMapper.pageInfo(initPage, hairdresserPageBo);
    }

    @Override
    public Hairdresser getByUserId(Long userId) {
        return this.getOne(new LambdaQueryWrapper<Hairdresser>()
                .eq(Hairdresser::getUserId, userId)
        );
    }
}
