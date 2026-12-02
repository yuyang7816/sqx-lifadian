package com.sqx.app.hairdresser.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.app.hairdresser.domain.bo.*;
import com.sqx.app.hairdresser.domain.entity.Hairdresser;
import com.sqx.app.hairdresser.domain.vo.BusyHourBO;
import com.sqx.app.hairdresser.domain.vo.BusyHourVO;
import com.sqx.app.hairdresser.domain.vo.HairdresserVo;

/**
 * 发型师信息 服务类
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-06-26 15:54:46
 */
public interface HairdresserService {

    void saveInfo(HairdresserSaveBo hairdresserSaveBo);

    IPage<HairdresserVo> pageInfo(HairdresserPageBo hairdresserPageBo);

    HairdresserVo info(HairdresserInfoBo hairdresserInfoBo);

    void updateInfo(HairdresserUpdateBo hairdresserUpdateBo);

    void delete(HairdresserInfoBo hairdresserInfoBo);

    IPage<HairdresserVo> pageByItem(HairdresserPageByItemBo hairdresserPageByItemBo);

    void save(HairdresserSaveBo hairdresserSaveBo);

    Long countShopHairdresser(Long shopId);

    HairdresserVo hairdresserInfo(Long userId);

    void remove(HairdresserRemoveBo hairdresserRemoveBo);

    void updateStatus(HairdresserUpdateStatusBo hairdresserUpdateStatusBo);

    BusyHourVO busyHour(BusyHourBO busyHourBO);
}
