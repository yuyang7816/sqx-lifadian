package com.sqx.app.vip.user.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.app.vip.user.domain.vo.UserVipVo;
import com.sqx.app.vip.user.db.service.IUserVipService;
import com.sqx.app.vip.user.domain.bo.UserVipInfoBo;
import com.sqx.app.vip.user.domain.bo.UserVipPageBo;
import com.sqx.app.vip.user.domain.bo.UserVipSaveBo;
import com.sqx.app.vip.user.domain.bo.UserVipUpdateBo;
import com.sqx.app.vip.user.domain.entity.UserVip;
import com.sqx.app.vip.user.service.UserVipService;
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
 * 用户会员 服务实现类
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-07-08 11:22:43
 */
@Service
public class UserVipServiceImpl implements UserVipService {

    @Resource
    private IUserVipService iUserVipService;

    @Override
    public void saveInfo(UserVipSaveBo userVipSaveBo) {
        UserVip userVip = new UserVip();
        BeanUtils.copyProperties(userVipSaveBo, userVip);

        iUserVipService.save(userVip);
    }

    @Override
    public IPage<UserVipVo> pageInfo(UserVipPageBo userVipPageBo) {
        Page<UserVip> initPage = PageUtil.initPage(userVipPageBo.getPage(), userVipPageBo.getLimit());

        QueryWrapper<UserVip> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .orderByDesc(UserVip::getCreateTime);

        IPage<UserVip> iPage = iUserVipService.page(initPage, queryWrapper);
        List<UserVipVo> voList = new ArrayList<>();
        if (CollectionUtils.isNotEmpty(iPage.getRecords())) {
            for (UserVip record : iPage.getRecords()) {
                UserVipVo vo = new UserVipVo();
                BeanUtils.copyProperties(record, vo);

                voList.add(vo);
            }
        }

        IPage<UserVipVo> voIPage = PageUtil.copyPage(iPage, voList);
        return voIPage;
    }

    @Override
    public UserVipVo info(UserVipInfoBo userVipInfoBo) {
        UserVip userVip = iUserVipService.getById(userVipInfoBo.getId());
        if (Objects.isNull(userVip)) {
            throw new BizException("信息不存在");
        }

        UserVipVo vo = new UserVipVo();
        BeanUtils.copyProperties(userVip, vo);
        return vo;
    }

    @Override
    public void updateInfo(UserVipUpdateBo userVipUpdateBo) {
        UserVip userVip = new UserVip();
        BeanUtils.copyProperties(userVipUpdateBo, userVip);

        iUserVipService.updateById(userVip);
    }

    @Override
    public void delete(UserVipInfoBo userVipInfoBo) {
        iUserVipService.removeById(userVipInfoBo.getId());
    }
}
