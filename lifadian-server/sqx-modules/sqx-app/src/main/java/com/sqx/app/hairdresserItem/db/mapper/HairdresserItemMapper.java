package com.sqx.app.hairdresserItem.db.mapper;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.app.hairdresserItem.domain.bo.HairdresserItemPageBo;
import com.sqx.app.hairdresserItem.domain.entity.HairdresserItem;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.sqx.app.hairdresserItem.domain.vo.HairdresserItemVo;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * <p>
 * 发型师服务项目 Mapper 接口
 * </p>
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-06-27 09:48:24
 */
public interface HairdresserItemMapper extends BaseMapper<HairdresserItem> {

    IPage<HairdresserItemVo> pageInfo(Page<HairdresserItem> initPage, @Param("param") HairdresserItemPageBo hairdresserItemPageBo);

    HairdresserItemVo info(@Param("id") Long id);

    HairdresserItemVo hairdresserItem(@Param("hairdresserId") Long hairdresserId, @Param("itemId") Long itemId);

    List<HairdresserItemVo> hairdresserItemList(@Param("hairdresserId") Long hairdresserId);
}
