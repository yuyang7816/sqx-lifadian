package com.sqx.app.production.db.service.impl;

import com.sqx.app.production.domain.entity.Production;
import com.sqx.app.production.db.mapper.ProductionMapper;
import com.sqx.app.production.db.service.IProductionService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/**
 * <p>
 * 作品 服务实现类
 * </p>
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-06-26 16:06:51
 */
@Service
public class IProductionServiceImpl extends ServiceImpl<ProductionMapper, Production> implements IProductionService {

    @Resource
    private ProductionMapper productionMapper;

    @Override
    public Map<Long, Long> countHairdresserProduction(List<Long> hairdresserIds) {
        return productionMapper.countHairdresserProduction(hairdresserIds);
    }
}
