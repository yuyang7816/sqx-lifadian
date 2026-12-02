package com.sqx.app.hairdresser.db.mapper;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.app.hairdresser.domain.bo.HairdresserPageBo;
import com.sqx.app.hairdresser.domain.bo.HairdresserPageByItemBo;
import com.sqx.app.hairdresser.domain.entity.Hairdresser;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.sqx.app.hairdresser.domain.vo.HairdresserVo;
import org.apache.ibatis.annotations.Param;

/**
 * <p>
 * 发型师信息 Mapper 接口
 * </p>
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-06-26 15:54:46
 */
public interface HairdresserMapper extends BaseMapper<Hairdresser> {

    IPage<HairdresserVo> pageByItem(Page<Hairdresser> initPage, @Param("param") HairdresserPageByItemBo hairdresserPageByItemBo);

    IPage<HairdresserVo> pageInfo(Page<Hairdresser> initPage, @Param("param") HairdresserPageBo hairdresserPageBo);
}
