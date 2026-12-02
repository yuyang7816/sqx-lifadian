package com.sqx.app.vip.user.db.service;

import com.sqx.app.vip.user.domain.entity.UserVip;
import com.baomidou.mybatisplus.extension.service.IService;
import com.sqx.app.vip.user.domain.vo.UserVipVo;

/**
 * <p>
 * 用户会员 服务类
 * </p>
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-07-08 11:22:43
 */
public interface IUserVipService extends IService<UserVip> {

    UserVipVo getUserVip(Long userId);
}
