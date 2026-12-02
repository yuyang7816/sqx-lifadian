package com.sqx.app.hairdresserItem.db.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.app.hairdresserItem.domain.bo.HairdresserItemPageBo;
import com.sqx.app.hairdresserItem.domain.entity.HairdresserItem;
import com.baomidou.mybatisplus.extension.service.IService;
import com.sqx.app.hairdresserItem.domain.vo.HairdresserItemVo;
import org.apache.ibatis.annotations.Param;

import javax.validation.constraints.NotNull;
import java.util.List;

/**
 * <p>
 * 发型师服务项目 服务类
 * </p>
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-06-27 09:48:24
 */
public interface IHairdresserItemService extends IService<HairdresserItem> {

    IPage<HairdresserItemVo> pageInfo(Page<HairdresserItem> initPage, HairdresserItemPageBo hairdresserItemPageBo);

    HairdresserItemVo info(Long id);

    HairdresserItemVo hairdresserItem(Long hairdresserId, Long itemId);

    List<HairdresserItemVo> hairdresserItemList(Long hairdresserId);
}
