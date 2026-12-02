package com.sqx.app.appointment.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.app.appointment.domain.bo.*;
import com.sqx.app.appointment.domain.vo.AppointmentVo;
import com.sqx.app.appointment.domain.vo.HairdresserAppointmentVo;
import com.sqx.app.appointment.service.AppointmentService;
import com.sqx.app.hairdresser.domain.entity.Hairdresser;
import com.sqx.app.hairdresser.domain.vo.HairdresserVo;
import com.sqx.app.order.domain.bo.HairdresserOrderBO;
import com.sqx.app.order.domain.vo.HairdresserOrderVO;
import com.sqx.common.core.domain.Result;
import com.sqx.common.shiro.app.annotation.Login;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

/**
 * 预约时间 前端控制器
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-06-27 09:50:04
 */
@Tag(name = "用户端-预约时间", description = "用户端-预约时间")
@RestController
@RequestMapping("/app/appointment")
public class AppAppointmentController {

    @Resource
    private AppointmentService appointmentService;

    /**
     * 更新
     */
    @Operation(summary = "更新")
    @PostMapping("update")
    public Result<Void> update(@RequestBody @Validated AppointmentUpdateBo appointmentUpdateBo) {
        appointmentService.updateInfo(appointmentUpdateBo);
        return Result.success();
    }

    /**
     * 列表
     */
    @Operation(summary = "列表")
    @ApiResponse(content = @Content(schema = @Schema(implementation = AppointmentVo.class)))
    @PostMapping("page")
    public Result<IPage<AppointmentVo>> page(@RequestBody @Validated AppointmentPageBo appointmentPageBo) {
        IPage<AppointmentVo> voIPage = appointmentService.pageInfo(appointmentPageBo);
        return Result.success(voIPage);
    }

    /**
     * 信息
     */
    @Operation(summary = "信息")
    @ApiResponse(content = @Content(schema = @Schema(implementation = AppointmentVo.class)))
    @PostMapping("info")
    public Result<AppointmentVo> info(@RequestBody @Validated AppointmentInfoBo appointmentInfoBo) {
        AppointmentVo vo = appointmentService.info(appointmentInfoBo);
        return Result.success(vo);
    }

    @Operation(summary = "发型师时间")
    @ApiResponse(content = @Content(schema = @Schema(implementation = AppointmentVo.class)))
    @PostMapping("timePeriod")
    public Result<HairdresserAppointmentVo> hairdresserAppointment(@RequestBody @Validated HairdresserAppointmentBo hairdresserAppointmentBo) {
        HairdresserAppointmentVo vo = appointmentService.hairdresserAppointment(hairdresserAppointmentBo);
        return Result.success(vo);
    }

    @Operation(summary = "理发师我的服务")
    @PostMapping("hairdresserOrder")
    public Result<IPage<HairdresserOrderVO>> hairdresserOrder(@RequestBody @Validated HairdresserOrderBO hairdresserOrderBO) {
        IPage<HairdresserOrderVO> voiPage = appointmentService.hairdresserOrder(hairdresserOrderBO);
        return Result.success(voiPage);
    }
}
