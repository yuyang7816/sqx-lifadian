package com.sqx.app.production.db.service;

import com.sqx.app.production.domain.entity.Production;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;
import java.util.Map;

/**
 * <p>
 * 作品 服务类
 * </p>
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-06-26 16:06:51
 */
public interface IProductionService extends IService<Production> {

    Map<Long, Long> countHairdresserProduction(List<Long> hairdresserIds);
}
