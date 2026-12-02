package com.sqx.app.hairdresserApply.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.app.hairdresserApply.domain.bo.*;
import com.sqx.app.hairdresserApply.domain.entity.HairdresserApply;
import com.sqx.app.hairdresserApply.domain.vo.HairdresserApplyVo;
import com.sqx.app.hairdresserApply.service.HairdresserApplyService;
import com.sqx.common.core.domain.Result;
import com.sqx.common.shiro.app.annotation.Login;
import com.sqx.common.shiro.utils.UserContextHolder;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

/**
 * 发型师申请 前端控制器
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-09-15 16:11:45
 */
@Tag(name = "用户端-发型师申请", description = "用户端-发型师申请")
@RestController
@RequestMapping("/app/hairdresserApply")
public class AppHairdresserApplyController {

    @Resource
    private HairdresserApplyService hairdresserApplyService;

    /**
     * 保存
     */
    @Login
    @Operation(summary = "保存")
    @PostMapping("save")
    public Result<Void> save(@RequestBody @Validated HairdresserApplySaveBo hairdresserApplySaveBo) {
        hairdresserApplySaveBo.setUserId(UserContextHolder.getAppUserId());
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

    @Operation(summary = "更新状态")
    @PostMapping("updateStatus")
    public Result<Void> updateStatus(@RequestBody @Validated HairdresserApplyUpdateStatusBo hairdresserApplyUpdateStatusBo) {
        hairdresserApplyService.updateStatus(hairdresserApplyUpdateStatusBo);
        return Result.success();
    }

    @Login
    @Operation(summary = "查看我的申请")
    @GetMapping("my")
    public Result<HairdresserApply> my() {
        HairdresserApply vo = hairdresserApplyService.my();
        return Result.success(vo);
    }
}
