package com.sqx.app.vip.user.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.app.vip.user.domain.bo.UserVipInfoBo;
import com.sqx.app.vip.user.domain.bo.UserVipPageBo;
import com.sqx.app.vip.user.domain.bo.UserVipSaveBo;
import com.sqx.app.vip.user.domain.bo.UserVipUpdateBo;
import com.sqx.app.vip.user.domain.vo.UserVipVo;

/**
 * 用户会员 服务类
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-07-08 11:22:43
 */
public interface UserVipService {

    void saveInfo(UserVipSaveBo userVipSaveBo);

    IPage<UserVipVo> pageInfo(UserVipPageBo userVipPageBo);

    UserVipVo info(UserVipInfoBo userVipInfoBo);

    void updateInfo(UserVipUpdateBo userVipUpdateBo);

    void delete(UserVipInfoBo userVipInfoBo);
}
