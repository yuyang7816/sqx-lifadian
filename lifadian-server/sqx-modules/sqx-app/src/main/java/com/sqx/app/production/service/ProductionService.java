package com.sqx.app.production.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.app.production.domain.bo.ProductionInfoBo;
import com.sqx.app.production.domain.bo.ProductionPageBo;
import com.sqx.app.production.domain.bo.ProductionSaveBo;
import com.sqx.app.production.domain.bo.ProductionUpdateBo;
import com.sqx.app.production.domain.vo.ProductionVo;

/**
 * 作品 服务类
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-06-26 16:06:51
 */
public interface ProductionService {

    void saveInfo(ProductionSaveBo productionSaveBo);

    IPage<ProductionVo> pageInfo(ProductionPageBo productionPageBo);

    ProductionVo info(ProductionInfoBo productionInfoBo);

    void updateInfo(ProductionUpdateBo productionUpdateBo);

    void delete(ProductionInfoBo productionInfoBo);
}
