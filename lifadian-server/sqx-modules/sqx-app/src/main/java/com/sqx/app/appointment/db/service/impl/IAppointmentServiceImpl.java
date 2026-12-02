package com.sqx.app.appointment.db.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.app.appointment.domain.bo.AppointmentPageBo;
import com.sqx.app.appointment.domain.entity.Appointment;
import com.sqx.app.appointment.db.mapper.AppointmentMapper;
import com.sqx.app.appointment.db.service.IAppointmentService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sqx.app.appointment.domain.vo.AppointmentVo;
import com.sqx.app.order.domain.bo.HairdresserOrderBO;
import com.sqx.app.order.domain.vo.HairdresserOrderVO;
import com.sqx.app.statistics.domain.HairdresserTodayVO;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;

/**
 * <p>
 * 预约时间 服务实现类
 * </p>
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-06-27 09:50:04
 */
@Service
public class IAppointmentServiceImpl extends ServiceImpl<AppointmentMapper, Appointment> implements IAppointmentService {

    @Override
    public IPage<AppointmentVo> pageInfo(Page<Appointment> initPage, AppointmentPageBo appointmentPageBo) {
        return this.baseMapper.pageInfo(initPage, appointmentPageBo);
    }

    @Override
    public List<HairdresserTodayVO> listHairdresserService(Long hairdresserId, LocalDateTime startTime, LocalDateTime endTime) {
        return this.baseMapper.listHairdresserService(hairdresserId, startTime, endTime);
    }

    @Override
    public IPage<HairdresserOrderVO> hairdresserOrder(Page<HairdresserOrderVO> initPage, HairdresserOrderBO hairdresserOrderBO) {
        return this.baseMapper.hairdresserOrder(initPage, hairdresserOrderBO);
    }
}
