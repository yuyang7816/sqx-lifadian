package com.sqx.app.production.db.mapper;

import com.sqx.app.production.domain.entity.Production;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * <p>
 * 作品 Mapper 接口
 * </p>
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-06-26 16:06:51
 */
public interface ProductionMapper extends BaseMapper<Production> {

    Map<Long, Long> countHairdresserProduction(@Param("hairdresserIds") List<Long> hairdresserIds);
}
