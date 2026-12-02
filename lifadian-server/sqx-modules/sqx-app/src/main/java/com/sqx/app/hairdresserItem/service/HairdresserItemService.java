package com.sqx.app.hairdresserItem.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.app.hairdresser.domain.vo.HairdresserVo;
import com.sqx.app.hairdresserItem.domain.bo.*;
import com.sqx.app.hairdresserItem.domain.vo.HairdresserItemVo;

import java.util.List;

/**
 * 发型师服务项目 服务类
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-06-27 09:48:24
 */
public interface HairdresserItemService {

    void saveInfo(HairdresserItemSaveBo hairdresserItemSaveBo);

    IPage<HairdresserItemVo> pageInfo(HairdresserItemPageBo hairdresserItemPageBo);

    HairdresserItemVo info(HairdresserItemInfoBo hairdresserItemInfoBo);

    void updateInfo(HairdresserItemUpdateBo hairdresserItemUpdateBo);

    void delete(HairdresserItemInfoBo hairdresserItemInfoBo);

    HairdresserItemVo hairdresserItem(HairdresserItemBo hairdresserItemBo);

    List<HairdresserItemVo> hairdresserItemList(Long hairdresserId);
}
