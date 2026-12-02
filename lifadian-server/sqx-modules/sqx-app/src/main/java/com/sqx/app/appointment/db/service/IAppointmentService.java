package com.sqx.app.appointment.db.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.app.appointment.domain.bo.AppointmentPageBo;
import com.sqx.app.appointment.domain.entity.Appointment;
import com.baomidou.mybatisplus.extension.service.IService;
import com.sqx.app.appointment.domain.vo.AppointmentVo;
import com.sqx.app.order.domain.bo.HairdresserOrderBO;
import com.sqx.app.order.domain.vo.HairdresserOrderVO;
import com.sqx.app.statistics.domain.HairdresserTodayVO;

import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 预约时间 服务类
 * </p>
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-06-27 09:50:04
 */
public interface IAppointmentService extends IService<Appointment> {

    IPage<AppointmentVo> pageInfo(Page<Appointment> initPage, AppointmentPageBo appointmentPageBo);

    List<HairdresserTodayVO> listHairdresserService(Long hairdresserId, LocalDateTime startTime, LocalDateTime endTime);

    IPage<HairdresserOrderVO> hairdresserOrder(Page<HairdresserOrderVO> initPage, HairdresserOrderBO hairdresserOrderBO);
}
