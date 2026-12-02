package com.sqx.app.serviceItem.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.app.serviceItem.domain.bo.*;
import com.sqx.app.serviceItem.domain.vo.ServiceItemVo;
import com.sqx.app.serviceItem.db.service.IServiceItemService;
import com.sqx.app.serviceItem.domain.entity.ServiceItem;
import com.sqx.app.serviceItem.domain.vo.ShopServiceItemCountVO;
import com.sqx.app.serviceItem.enums.ServiceItemStatus;
import com.sqx.app.serviceItem.service.ServiceItemService;
import com.sqx.common.core.exception.BizException;
import com.sqx.common.mybatis.utils.PageUtil;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.util.Strings;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 服务项目 服务实现类
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-06-27 09:46:43
 */
@Service
public class ServiceItemServiceImpl implements ServiceItemService {

    @Resource
    private IServiceItemService iServiceItemService;

    @Override
    public void saveInfo(ServiceItemSaveBo serviceItemSaveBo) {
        ServiceItem serviceItem = new ServiceItem();
        BeanUtils.copyProperties(serviceItemSaveBo, serviceItem);
        serviceItem.setStatus(1);

        iServiceItemService.save(serviceItem);
    }

    @Override
    public IPage<ServiceItemVo> pageInfo(ServiceItemPageBo serviceItemPageBo) {
        Page<ServiceItem> initPage = PageUtil.initPage(serviceItemPageBo.getPage(), serviceItemPageBo.getLimit());

        IPage<ServiceItemVo> iPage = iServiceItemService.pageInfo(initPage, serviceItemPageBo);
        List<ServiceItemVo> voList = new ArrayList<>();
        if (CollectionUtils.isNotEmpty(iPage.getRecords())) {
            for (ServiceItem record : iPage.getRecords()) {
                ServiceItemVo vo = new ServiceItemVo();
                BeanUtils.copyProperties(record, vo);

                voList.add(vo);
            }
        }

        IPage<ServiceItemVo> voIPage = PageUtil.copyPage(iPage, voList);
        return voIPage;
    }

    @Override
    public ServiceItemVo info(ServiceItemInfoBo serviceItemInfoBo) {
        ServiceItem serviceItem = iServiceItemService.getById(serviceItemInfoBo.getId());
        if (Objects.isNull(serviceItem)) {
            throw new BizException("信息不存在");
        }

        ServiceItemVo vo = new ServiceItemVo();
        BeanUtils.copyProperties(serviceItem, vo);
        return vo;
    }

    @Override
    public void updateInfo(ServiceItemUpdateBo serviceItemUpdateBo) {
        ServiceItem serviceItem = new ServiceItem();
        BeanUtils.copyProperties(serviceItemUpdateBo, serviceItem);
        serviceItem.setStatus(1);

        iServiceItemService.updateById(serviceItem);

        // 为了修复mybatis plus恶心的bug
        if (StringUtils.isBlank(serviceItemUpdateBo.getSlideImg())) {
            iServiceItemService.update(new ServiceItem(), new LambdaUpdateWrapper<ServiceItem>()
                    .eq(ServiceItem::getId, serviceItemUpdateBo.getId())
                    .set(ServiceItem::getSlideImg, "")
            );
        }
    }

    @Override
    public void delete(ServiceItemInfoBo serviceItemInfoBo) {
        iServiceItemService.removeById(serviceItemInfoBo.getId());
    }

    @Override
    public List<ShopServiceItemCountVO> shopServiceItemCount(Long shopId) {
        List<ShopServiceItemCountVO> voList = iServiceItemService.shopServiceItemCount(shopId);

        Map<Integer, Integer> voMap = voList.stream()
                .collect(HashMap::new, (map, item) -> map.put(item.getStatus(), item.getCount()), Map::putAll);

        List<ShopServiceItemCountVO> vos = new ArrayList<>();
        for (ServiceItemStatus serviceItemStatus : ServiceItemStatus.values()) {
            ShopServiceItemCountVO vo = new ShopServiceItemCountVO();
            vo.setStatus(serviceItemStatus.getValue());
            vo.setCount(voMap.getOrDefault(serviceItemStatus.getValue(), 0));

            vos.add(vo);
        }

        return vos;
    }

    @Override
    public void updateStatus(ServiceItemUpdateStatusBo serviceItemUpdateStatusBo) {
        iServiceItemService.update(new LambdaUpdateWrapper<ServiceItem>()
                .eq(ServiceItem::getId, serviceItemUpdateStatusBo.getId())
                .set(ServiceItem::getStatus, serviceItemUpdateStatusBo.getStatus())
        );
    }
}
