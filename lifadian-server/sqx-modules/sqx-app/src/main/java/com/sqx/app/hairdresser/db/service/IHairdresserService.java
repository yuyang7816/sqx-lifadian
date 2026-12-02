package com.sqx.app.hairdresser.db.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.app.hairdresser.domain.bo.HairdresserPageBo;
import com.sqx.app.hairdresser.domain.entity.Hairdresser;
import com.baomidou.mybatisplus.extension.service.IService;
import com.sqx.app.hairdresser.domain.vo.HairdresserVo;

/**
 * <p>
 * 发型师信息 服务类
 * </p>
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-06-26 15:54:46
 */
public interface IHairdresserService extends IService<Hairdresser> {

    IPage<HairdresserVo> pageInfo(Page<Hairdresser> initPage, HairdresserPageBo hairdresserPageBo);

    Hairdresser getByUserId(Long userId);
}
