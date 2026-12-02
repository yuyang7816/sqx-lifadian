package com.sqx.app.vip.info.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.app.vip.info.domain.bo.VipInfoInfoBo;
import com.sqx.app.vip.info.domain.bo.VipInfoPageBo;
import com.sqx.app.vip.info.domain.bo.VipInfoSaveBo;
import com.sqx.app.vip.info.domain.bo.VipInfoUpdateBo;
import com.sqx.app.vip.info.domain.vo.VipInfoVo;

import java.util.List;

/**
 * 会员信息 服务类
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-07-08 11:19:32
 */
public interface VipInfoService {

    void saveInfo(VipInfoSaveBo vipInfoSaveBo);

    IPage<VipInfoVo> pageInfo(VipInfoPageBo vipInfoPageBo);

    VipInfoVo info(VipInfoInfoBo vipInfoInfoBo);

    void updateInfo(VipInfoUpdateBo vipInfoUpdateBo);

    void delete(VipInfoInfoBo vipInfoInfoBo);

    List<VipInfoVo> listInfo();
}
