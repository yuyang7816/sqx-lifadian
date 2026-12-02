package com.sqx.app.vip.equity.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.app.vip.equity.domain.bo.VipEquityInfoBo;
import com.sqx.app.vip.equity.domain.bo.VipEquityPageBo;
import com.sqx.app.vip.equity.domain.bo.VipEquitySaveBo;
import com.sqx.app.vip.equity.domain.bo.VipEquityUpdateBo;
import com.sqx.app.vip.equity.domain.vo.VipEquityVo;

import java.util.List;

/**
 * 会员权益 服务类
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-07-08 11:24:38
 */
public interface VipEquityService {

    void saveInfo(VipEquitySaveBo vipEquitySaveBo);

    IPage<VipEquityVo> pageInfo(VipEquityPageBo vipEquityPageBo);

    VipEquityVo info(VipEquityInfoBo vipEquityInfoBo);

    void updateInfo(VipEquityUpdateBo vipEquityUpdateBo);

    void delete(VipEquityInfoBo vipEquityInfoBo);

    List<VipEquityVo> listInfo();

}
