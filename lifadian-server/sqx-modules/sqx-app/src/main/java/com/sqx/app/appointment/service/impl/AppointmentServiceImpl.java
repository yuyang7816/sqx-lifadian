package com.sqx.app.appointment.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.app.appointment.domain.HairdresserAppointmentTimeDto;
import com.sqx.app.appointment.domain.bo.*;
import com.sqx.app.appointment.domain.vo.AppointmentVo;
import com.sqx.app.appointment.db.service.IAppointmentService;
import com.sqx.app.appointment.domain.entity.Appointment;
import com.sqx.app.appointment.domain.vo.HairdresserAppointmentVo;
import com.sqx.app.appointment.service.AppointmentService;
import com.sqx.app.order.domain.bo.HairdresserOrderBO;
import com.sqx.app.order.domain.vo.HairdresserOrderVO;
import com.sqx.app.timePeriod.db.service.ITimePeriodService;
import com.sqx.app.timePeriod.domain.entity.TimePeriod;
import com.sqx.common.core.exception.BizException;
import com.sqx.common.mybatis.utils.PageUtil;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * 预约时间 服务实现类
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-06-27 09:50:04
 */
@Service
public class AppointmentServiceImpl implements AppointmentService {

    @Resource
    private IAppointmentService iAppointmentService;
    @Resource
    private ITimePeriodService iTimePeriodService;

    @Override
    public void saveInfo(AppointmentSaveBo appointmentSaveBo) {
        Appointment appointment = new Appointment();
        BeanUtils.copyProperties(appointmentSaveBo, appointment);

        iAppointmentService.save(appointment);
    }

    @Override
    public IPage<AppointmentVo> pageInfo(AppointmentPageBo appointmentPageBo) {
        Page<Appointment> initPage = PageUtil.initPage(appointmentPageBo.getPage(), appointmentPageBo.getLimit());

        IPage<AppointmentVo> voIPage = iAppointmentService.pageInfo(initPage, appointmentPageBo);
        return voIPage;
    }

    @Override
    public AppointmentVo info(AppointmentInfoBo appointmentInfoBo) {
        Appointment appointment = iAppointmentService.getById(appointmentInfoBo.getId());
        if (Objects.isNull(appointment)) {
            throw new BizException("信息不存在");
        }

        AppointmentVo vo = new AppointmentVo();
        BeanUtils.copyProperties(appointment, vo);
        return vo;
    }

    @Override
    public void updateInfo(AppointmentUpdateBo appointmentUpdateBo) {
        Appointment appointment = new Appointment();
        BeanUtils.copyProperties(appointmentUpdateBo, appointment);

        iAppointmentService.updateById(appointment);
    }

    @Override
    public void delete(AppointmentInfoBo appointmentInfoBo) {
        iAppointmentService.removeById(appointmentInfoBo.getId());
    }

    @Override
    public HairdresserAppointmentVo hairdresserAppointment(HairdresserAppointmentBo hairdresserAppointmentBo) {
        // 查询所有的时间段
        List<TimePeriod> timePeriodList = iTimePeriodService.list();

        // 查询已被占用的时间段
        List<Appointment> appointmentList = findAppointmentedTime(hairdresserAppointmentBo.getHairdresserId(), hairdresserAppointmentBo.getAppointmentDate());

        HairdresserAppointmentVo vo = new HairdresserAppointmentVo();
        vo.setTimePeriodList(timePeriodList);
        vo.setAppointmentList(appointmentList);

        return vo;
    }

    @Override
    public IPage<HairdresserOrderVO> hairdresserOrder(HairdresserOrderBO hairdresserOrderBO) {
        Page<HairdresserOrderVO> initPage = PageUtil.initPage(hairdresserOrderBO.getPage(), hairdresserOrderBO.getLimit());
        return iAppointmentService.hairdresserOrder(initPage, hairdresserOrderBO);
    }

    private List<Appointment> findAppointmentedTime(Long hairdresserId, LocalDate appointmentDate) {
        QueryWrapper<Appointment> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .eq(Appointment::getHairdresserId, hairdresserId)
                .eq(Appointment::getAppointmentDate, appointmentDate)
                .eq(Appointment::getStatus, 1);

        return iAppointmentService.list(queryWrapper);
    }
}
