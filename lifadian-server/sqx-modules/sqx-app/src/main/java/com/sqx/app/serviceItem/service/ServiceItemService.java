package com.sqx.app.serviceItem.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.app.serviceItem.domain.bo.*;
import com.sqx.app.serviceItem.domain.vo.ServiceItemVo;
import com.sqx.app.serviceItem.domain.vo.ShopServiceItemCountVO;

import java.util.List;

/**
 * 服务项目 服务类
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-06-27 09:46:43
 */
public interface ServiceItemService {

    void saveInfo(ServiceItemSaveBo serviceItemSaveBo);

    IPage<ServiceItemVo> pageInfo(ServiceItemPageBo serviceItemPageBo);

    ServiceItemVo info(ServiceItemInfoBo serviceItemInfoBo);

    void updateInfo(ServiceItemUpdateBo serviceItemUpdateBo);

    void delete(ServiceItemInfoBo serviceItemInfoBo);

    List<ShopServiceItemCountVO> shopServiceItemCount(Long shopId);

    void updateStatus(ServiceItemUpdateStatusBo serviceItemUpdateStatusBo);
}
