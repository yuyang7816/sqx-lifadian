package com.sqx.app.serviceItem.db.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.app.serviceItem.domain.bo.ServiceItemPageBo;
import com.sqx.app.serviceItem.domain.entity.ServiceItem;
import com.baomidou.mybatisplus.extension.service.IService;
import com.sqx.app.serviceItem.domain.vo.ServiceItemVo;
import com.sqx.app.serviceItem.domain.vo.ShopServiceItemCountVO;

import java.util.List;

/**
 * <p>
 * 服务项目 服务类
 * </p>
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-06-27 09:46:43
 */
public interface IServiceItemService extends IService<ServiceItem> {

    IPage<ServiceItemVo> pageInfo(Page<ServiceItem> initPage, ServiceItemPageBo serviceItemPageBo);

    List<ShopServiceItemCountVO> shopServiceItemCount(Long shopId);
}
