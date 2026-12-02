package com.sqx.app.serviceType.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.app.serviceType.domain.vo.ServiceTypeVo;
import com.sqx.app.serviceType.db.service.IServiceTypeService;
import com.sqx.app.serviceType.domain.bo.ServiceTypeInfoBo;
import com.sqx.app.serviceType.domain.bo.ServiceTypePageBo;
import com.sqx.app.serviceType.domain.bo.ServiceTypeSaveBo;
import com.sqx.app.serviceType.domain.bo.ServiceTypeUpdateBo;
import com.sqx.app.serviceType.domain.entity.ServiceType;
import com.sqx.app.serviceType.service.ServiceTypeService;
import com.sqx.common.core.exception.BizException;
import com.sqx.common.mybatis.utils.PageUtil;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * 服务项目类型 服务实现类
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-06-27 10:28:50
 */
@Service
public class ServiceTypeServiceImpl implements ServiceTypeService {

    @Resource
    private IServiceTypeService iServiceTypeService;

    @Override
    public void saveInfo(ServiceTypeSaveBo serviceTypeSaveBo) {
        if (checkExistsByName(serviceTypeSaveBo.getName())) {
            throw new BizException("服务类型已存在");
        }

        ServiceType serviceType = new ServiceType();
        BeanUtils.copyProperties(serviceTypeSaveBo, serviceType);

        iServiceTypeService.save(serviceType);
    }

    private boolean checkExistsByName(String name) {
        QueryWrapper<ServiceType> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ServiceType::getName, name.trim());

        return iServiceTypeService.exists(queryWrapper);
    }

    @Override
    public IPage<ServiceTypeVo> pageInfo(ServiceTypePageBo serviceTypePageBo) {
        Page<ServiceType> initPage = PageUtil.initPage(serviceTypePageBo.getPage(), serviceTypePageBo.getLimit());

        QueryWrapper<ServiceType> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .orderByDesc(ServiceType::getCreateTime);

        IPage<ServiceType> iPage = iServiceTypeService.page(initPage, queryWrapper);
        List<ServiceTypeVo> voList = new ArrayList<>();
        if (CollectionUtils.isNotEmpty(iPage.getRecords())) {
            for (ServiceType record : iPage.getRecords()) {
                ServiceTypeVo vo = new ServiceTypeVo();
                BeanUtils.copyProperties(record, vo);

                voList.add(vo);
            }
        }

        IPage<ServiceTypeVo> voIPage = PageUtil.copyPage(iPage, voList);
        return voIPage;
    }

    @Override
    public ServiceTypeVo info(ServiceTypeInfoBo serviceTypeInfoBo) {
        ServiceType serviceType = iServiceTypeService.getById(serviceTypeInfoBo.getId());
        if (Objects.isNull(serviceType)) {
            throw new BizException("信息不存在");
        }

        ServiceTypeVo vo = new ServiceTypeVo();
        BeanUtils.copyProperties(serviceType, vo);
        return vo;
    }

    @Override
    public void updateInfo(ServiceTypeUpdateBo serviceTypeUpdateBo) {
        ServiceType serviceType = new ServiceType();
        BeanUtils.copyProperties(serviceTypeUpdateBo, serviceType);

        iServiceTypeService.updateById(serviceType);
    }

    @Override
    public void delete(ServiceTypeInfoBo serviceTypeInfoBo) {
        iServiceTypeService.removeById(serviceTypeInfoBo.getId());
    }
}
