package com.sqx.app.appointment.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.app.appointment.domain.bo.*;
import com.sqx.app.appointment.domain.vo.AppointmentVo;
import com.sqx.app.appointment.domain.vo.HairdresserAppointmentVo;
import com.sqx.app.order.domain.bo.HairdresserOrderBO;
import com.sqx.app.order.domain.vo.HairdresserOrderVO;

/**
 * 预约时间 服务类
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-06-27 09:50:04
 */
public interface AppointmentService {

    void saveInfo(AppointmentSaveBo appointmentSaveBo);

    IPage<AppointmentVo> pageInfo(AppointmentPageBo appointmentPageBo);

    AppointmentVo info(AppointmentInfoBo appointmentInfoBo);

    void updateInfo(AppointmentUpdateBo appointmentUpdateBo);

    void delete(AppointmentInfoBo appointmentInfoBo);

    HairdresserAppointmentVo hairdresserAppointment(HairdresserAppointmentBo hairdresserAppointmentBo);

    IPage<HairdresserOrderVO> hairdresserOrder(HairdresserOrderBO hairdresserOrderBO);
}
