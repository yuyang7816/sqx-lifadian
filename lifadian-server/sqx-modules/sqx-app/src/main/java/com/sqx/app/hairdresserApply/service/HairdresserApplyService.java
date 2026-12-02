package com.sqx.app.hairdresserApply.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.app.hairdresserApply.domain.bo.*;
import com.sqx.app.hairdresserApply.domain.entity.HairdresserApply;
import com.sqx.app.hairdresserApply.domain.vo.HairdresserApplyVo;

/**
 * 发型师申请 服务类
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-09-15 16:11:45
 */
public interface HairdresserApplyService {

    void saveInfo(HairdresserApplySaveBo hairdresserApplySaveBo);

    IPage<HairdresserApplyVo> pageInfo(HairdresserApplyPageBo hairdresserApplyPageBo);

    HairdresserApplyVo info(HairdresserApplyInfoBo hairdresserApplyInfoBo);

    void updateInfo(HairdresserApplyUpdateBo hairdresserApplyUpdateBo);

    void delete(HairdresserApplyInfoBo hairdresserApplyInfoBo);

    void updateStatus(HairdresserApplyUpdateStatusBo hairdresserApplyUpdateStatusBo);

    HairdresserApply my();
}
