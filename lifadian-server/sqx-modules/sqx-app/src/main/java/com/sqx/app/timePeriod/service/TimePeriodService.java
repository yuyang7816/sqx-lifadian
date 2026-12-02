package com.sqx.app.timePeriod.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.app.timePeriod.domain.bo.TimePeriodInfoBo;
import com.sqx.app.timePeriod.domain.bo.TimePeriodPageBo;
import com.sqx.app.timePeriod.domain.bo.TimePeriodSaveBo;
import com.sqx.app.timePeriod.domain.bo.TimePeriodUpdateBo;
import com.sqx.app.timePeriod.domain.vo.TimePeriodVo;

/**
 * 预约时间段 服务类
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-06-30 10:10:28
 */
public interface TimePeriodService {

    void saveInfo(TimePeriodSaveBo timePeriodSaveBo);

    IPage<TimePeriodVo> pageInfo(TimePeriodPageBo timePeriodPageBo);

    TimePeriodVo info(TimePeriodInfoBo timePeriodInfoBo);

    void updateInfo(TimePeriodUpdateBo timePeriodUpdateBo);

    void delete(TimePeriodInfoBo timePeriodInfoBo);
}
