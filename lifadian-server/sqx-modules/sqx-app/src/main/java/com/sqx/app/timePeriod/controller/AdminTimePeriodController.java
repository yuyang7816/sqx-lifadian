package com.sqx.app.timePeriod.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.app.timePeriod.domain.vo.TimePeriodVo;
import com.sqx.app.timePeriod.domain.bo.TimePeriodInfoBo;
import com.sqx.app.timePeriod.domain.bo.TimePeriodPageBo;
import com.sqx.app.timePeriod.domain.bo.TimePeriodSaveBo;
import com.sqx.app.timePeriod.domain.bo.TimePeriodUpdateBo;
import com.sqx.app.timePeriod.service.TimePeriodService;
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
 * 预约时间段 前端控制器
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-06-30 10:10:28
 */
@Tag(name = "管理端-预约时间段", description = "管理端-预约时间段")
@RestController
@RequestMapping("/admin/timePeriod")
public class AdminTimePeriodController {

    @Resource
    private TimePeriodService timePeriodService;

    /**
     * 保存
     */
    @Operation(summary = "保存")
    @PostMapping("save")
    public Result<Void> save(@RequestBody @Validated TimePeriodSaveBo timePeriodSaveBo) {
        timePeriodService.saveInfo(timePeriodSaveBo);
        return Result.success();
    }

    /**
     * 列表
     */
    @Operation(summary = "列表")
    @ApiResponse(content = @Content(schema = @Schema(implementation = TimePeriodVo.class)))
    @PostMapping("page")
    public Result<IPage<TimePeriodVo>> page(@RequestBody @Validated TimePeriodPageBo timePeriodPageBo) {
        IPage<TimePeriodVo> voIPage = timePeriodService.pageInfo(timePeriodPageBo);
        return Result.success(voIPage);
    }

    /**
     * 信息
     */
    @Operation(summary = "信息")
    @ApiResponse(content = @Content(schema = @Schema(implementation = TimePeriodVo.class)))
    @PostMapping("info")
    public Result<TimePeriodVo> info(@RequestBody @Validated TimePeriodInfoBo timePeriodInfoBo) {
        TimePeriodVo vo = timePeriodService.info(timePeriodInfoBo);
        return Result.success(vo);
    }

    /**
     * 更新
     */
    @Operation(summary = "更新")
    @PostMapping("update")
    public Result<Void> update(@RequestBody @Validated TimePeriodUpdateBo timePeriodUpdateBo) {
        timePeriodService.updateInfo(timePeriodUpdateBo);
        return Result.success();
    }

    /**
     * 删除
     */
    @Operation(summary = "删除")
    @PostMapping("delete")
    public Result<Void> delete(@RequestBody @Validated TimePeriodInfoBo timePeriodInfoBo) {
        timePeriodService.delete(timePeriodInfoBo);
        return Result.success();
    }
}
