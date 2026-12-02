package com.sqx.app.serviceItem.db.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.app.serviceItem.domain.bo.ServiceItemPageBo;
import com.sqx.app.serviceItem.domain.entity.ServiceItem;
import com.sqx.app.serviceItem.db.mapper.ServiceItemMapper;
import com.sqx.app.serviceItem.db.service.IServiceItemService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sqx.app.serviceItem.domain.vo.ServiceItemVo;
import com.sqx.app.serviceItem.domain.vo.ShopServiceItemCountVO;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

/**
 * <p>
 * 服务项目 服务实现类
 * </p>
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-06-27 09:46:43
 */
@Service
public class IServiceItemServiceImpl extends ServiceImpl<ServiceItemMapper, ServiceItem> implements IServiceItemService {

    @Override
    public IPage<ServiceItemVo> pageInfo(Page<ServiceItem> initPage, ServiceItemPageBo serviceItemPageBo) {
        return this.baseMapper.pageInfo(initPage, serviceItemPageBo);
    }

    @Override
    public List<ShopServiceItemCountVO> shopServiceItemCount(Long shopId) {
        return this.baseMapper.shopServiceItemCount(shopId);
    }
}
