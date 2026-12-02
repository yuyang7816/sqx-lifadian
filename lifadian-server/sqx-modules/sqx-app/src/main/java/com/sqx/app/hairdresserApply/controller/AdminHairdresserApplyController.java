package com.sqx.app.hairdresserApply.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.app.hairdresserApply.domain.bo.*;
import com.sqx.app.hairdresserApply.domain.vo.HairdresserApplyVo;
import com.sqx.app.hairdresserApply.service.HairdresserApplyService;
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
 * 发型师申请 前端控制器
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-09-15 16:11:45
 */
@Tag(name = "管理端-发型师申请", description = "管理端-发型师申请")
@RestController
@RequestMapping("/admin/hairdresserApply")
public class AdminHairdresserApplyController {

    @Resource
    private HairdresserApplyService hairdresserApplyService;

    /**
     * 保存
     */
    @Operation(summary = "保存")
    @PostMapping("save")
    public Result<Void> save(@RequestBody @Validated HairdresserApplySaveBo hairdresserApplySaveBo) {
        hairdresserApplyService.saveInfo(hairdresserApplySaveBo);
        return Result.success();
    }

    /**
     * 列表
     */
    @Operation(summary = "列表")
    @ApiResponse(content = @Content(schema = @Schema(implementation = HairdresserApplyVo.class)))
    @PostMapping("page")
    public Result<IPage<HairdresserApplyVo>> page(@RequestBody @Validated HairdresserApplyPageBo hairdresserApplyPageBo) {
        IPage<HairdresserApplyVo> voIPage = hairdresserApplyService.pageInfo(hairdresserApplyPageBo);
        return Result.success(voIPage);
    }

    /**
     * 信息
     */
    @Operation(summary = "信息")
    @ApiResponse(content = @Content(schema = @Schema(implementation = HairdresserApplyVo.class)))
    @PostMapping("info")
    public Result<HairdresserApplyVo> info(@RequestBody @Validated HairdresserApplyInfoBo hairdresserApplyInfoBo) {
        HairdresserApplyVo vo = hairdresserApplyService.info(hairdresserApplyInfoBo);
        return Result.success(vo);
    }

    /**
     * 更新
     */
    @Operation(summary = "更新")
    @PostMapping("update")
    public Result<Void> update(@RequestBody @Validated HairdresserApplyUpdateBo hairdresserApplyUpdateBo) {
        hairdresserApplyService.updateInfo(hairdresserApplyUpdateBo);
        return Result.success();
    }

    /**
     * 删除
     */
    @Operation(summary = "删除")
    @PostMapping("delete")
    public Result<Void> delete(@RequestBody @Validated HairdresserApplyInfoBo hairdresserApplyInfoBo) {
        hairdresserApplyService.delete(hairdresserApplyInfoBo);
        return Result.success();
    }
}
