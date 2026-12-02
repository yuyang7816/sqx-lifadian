package com.sqx.app.vip.user.db.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.sqx.app.base.user.domain.vo.UserVo;
import com.sqx.app.vip.user.domain.entity.UserVip;
import com.sqx.app.vip.user.db.mapper.UserVipMapper;
import com.sqx.app.vip.user.db.service.IUserVipService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sqx.app.vip.user.domain.vo.UserVipVo;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.util.Objects;

/**
 * <p>
 * 用户会员 服务实现类
 * </p>
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-07-08 11:22:43
 */
@Service
public class IUserVipServiceImpl extends ServiceImpl<UserVipMapper, UserVip> implements IUserVipService {

    @Override
    public UserVipVo getUserVip(Long userId) {
        QueryWrapper<UserVip> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .eq(UserVip::getUserId, userId);

        UserVip userVip = this.getOne(queryWrapper);
        if (Objects.isNull(userVip)) {
            return null;
        }

        UserVipVo vo = new UserVipVo();
        BeanUtils.copyProperties(userVip, vo);

        return vo;
    }
}
