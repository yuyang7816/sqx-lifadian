package com.sqx.app.hairdresser.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.app.hairdresser.domain.bo.*;
import com.sqx.app.hairdresser.domain.vo.BusyHourBO;
import com.sqx.app.hairdresser.domain.vo.BusyHourVO;
import com.sqx.app.hairdresser.domain.vo.HairdresserVo;
import com.sqx.app.hairdresser.service.HairdresserService;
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
 * 发型师信息 前端控制器
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-06-26 15:54:46
 */
@Tag(name = "管理端-发型师信息", description = "管理端-发型师信息")
@RestController
@RequestMapping("/admin/hairdresser")
public class AdminHairdresserController {

    @Resource
    private HairdresserService hairdresserService;

    /**
     * 保存
     */
    @Operation(summary = "保存")
    @PostMapping("save")
    public Result<Void> save(@RequestBody @Validated HairdresserSaveBo hairdresserSaveBo) {
        hairdresserService.saveInfo(hairdresserSaveBo);
        return Result.success();
    }

    /**
     * 列表
     */
    @Operation(summary = "列表")
    @ApiResponse(content = @Content(schema = @Schema(implementation = HairdresserVo.class)))
    @PostMapping("page")
    public Result<IPage<HairdresserVo>> page(@RequestBody @Validated HairdresserPageBo hairdresserPageBo) {
        IPage<HairdresserVo> voIPage = hairdresserService.pageInfo(hairdresserPageBo);
        return Result.success(voIPage);
    }

    /**
     * 信息
     */
    @Operation(summary = "信息")
    @ApiResponse(content = @Content(schema = @Schema(implementation = HairdresserVo.class)))
    @PostMapping("info")
    public Result<HairdresserVo> info(@RequestBody @Validated HairdresserInfoBo hairdresserInfoBo) {
        HairdresserVo vo = hairdresserService.info(hairdresserInfoBo);
        return Result.success(vo);
    }

    /**
     * 更新
     */
    @Operation(summary = "更新")
    @PostMapping("update")
    public Result<Void> update(@RequestBody @Validated HairdresserUpdateBo hairdresserUpdateBo) {
        hairdresserService.updateInfo(hairdresserUpdateBo);
        return Result.success();
    }

    /**
     * 删除
     */
    @Operation(summary = "删除")
    @PostMapping("delete")
    public Result<Void> delete(@RequestBody @Validated HairdresserInfoBo hairdresserInfoBo) {
        hairdresserService.delete(hairdresserInfoBo);
        return Result.success();
    }

    @Operation(summary = "理发师忙时")
    @PostMapping("busyHour")
    public Result<BusyHourVO> busyHour(@RequestBody @Validated BusyHourBO busyHourBO) {
        BusyHourVO vo = hairdresserService.busyHour(busyHourBO);
        return Result.success(vo);
    }

    @Operation(summary = "店长踢出理发师")
    @PostMapping("remove")
    public Result<Void> remove(@RequestBody @Validated HairdresserRemoveBo hairdresserRemoveBo) {
        hairdresserService.remove(hairdresserRemoveBo);
        return Result.success();
    }
}
