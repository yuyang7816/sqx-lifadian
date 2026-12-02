package com.sqx.app.serviceType.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.app.serviceType.domain.bo.ServiceTypeInfoBo;
import com.sqx.app.serviceType.domain.bo.ServiceTypePageBo;
import com.sqx.app.serviceType.domain.bo.ServiceTypeSaveBo;
import com.sqx.app.serviceType.domain.bo.ServiceTypeUpdateBo;
import com.sqx.app.serviceType.domain.vo.ServiceTypeVo;

/**
 * 服务项目类型 服务类
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-06-27 10:28:50
 */
public interface ServiceTypeService {

    void saveInfo(ServiceTypeSaveBo serviceTypeSaveBo);

    IPage<ServiceTypeVo> pageInfo(ServiceTypePageBo serviceTypePageBo);

    ServiceTypeVo info(ServiceTypeInfoBo serviceTypeInfoBo);

    void updateInfo(ServiceTypeUpdateBo serviceTypeUpdateBo);

    void delete(ServiceTypeInfoBo serviceTypeInfoBo);
}
