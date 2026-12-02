package com.sqx.app.appointment.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.app.appointment.domain.vo.AppointmentVo;
import com.sqx.app.appointment.domain.bo.AppointmentInfoBo;
import com.sqx.app.appointment.domain.bo.AppointmentPageBo;
import com.sqx.app.appointment.domain.bo.AppointmentSaveBo;
import com.sqx.app.appointment.domain.bo.AppointmentUpdateBo;
import com.sqx.app.appointment.service.AppointmentService;
import com.sqx.common.core.domain.Result;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import javax.annotation.Resource;

/**
 * 预约时间 前端控制器
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-06-27 09:50:04
 */
@Tag(name = "管理端-预约时间", description = "管理端-预约时间")
@RestController
@RequestMapping("/admin/appointment")
public class AdminAppointmentController {

    @Resource
    private AppointmentService appointmentService;

    /**
     * 保存
     */
    @Operation(summary = "保存")
    @PostMapping("save")
    public Result<Void> save(@RequestBody @Validated AppointmentSaveBo appointmentSaveBo) {
        appointmentService.saveInfo(appointmentSaveBo);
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
     * 删除
     */
    @Operation(summary = "删除")
    @PostMapping("delete")
    public Result<Void> delete(@RequestBody @Validated AppointmentInfoBo appointmentInfoBo) {
        appointmentService.delete(appointmentInfoBo);
        return Result.success();
    }
}
