package com.sqx.app.appointment.db.mapper;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.app.appointment.domain.bo.AppointmentPageBo;
import com.sqx.app.appointment.domain.entity.Appointment;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.sqx.app.appointment.domain.vo.AppointmentVo;
import com.sqx.app.order.domain.bo.HairdresserOrderBO;
import com.sqx.app.order.domain.vo.HairdresserOrderVO;
import com.sqx.app.statistics.domain.HairdresserTodayVO;
import org.apache.ibatis.annotations.Param;

import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 预约时间 Mapper 接口
 * </p>
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-06-27 09:50:04
 */
public interface AppointmentMapper extends BaseMapper<Appointment> {

    IPage<AppointmentVo> pageInfo(Page<Appointment> initPage, @Param("param") AppointmentPageBo appointmentPageBo);

    List<HairdresserTodayVO> listHairdresserService(@Param("hairdresserId") Long hairdresserId,
                                                    @Param("startTime") LocalDateTime startTime,
                                                    @Param("endTime") LocalDateTime endTime);

    IPage<HairdresserOrderVO> hairdresserOrder(Page<HairdresserOrderVO> initPage, @Param("param") HairdresserOrderBO hairdresserOrderBO);
}
