package com.sqx.app.evaluate.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.app.evaluate.domain.bo.EvaluateInfoBo;
import com.sqx.app.evaluate.domain.bo.EvaluatePageBo;
import com.sqx.app.evaluate.domain.bo.EvaluateSaveBo;
import com.sqx.app.evaluate.domain.bo.EvaluateUpdateBo;
import com.sqx.app.evaluate.domain.vo.EvaluateVo;
import com.sqx.app.evaluate.service.EvaluateService;
import com.sqx.common.core.domain.Result;
import com.sqx.common.shiro.app.annotation.Login;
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
 * 评价 前端控制器
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-07-09 19:14:16
 */
@Tag(name = "用户端-评价", description = "用户端-评价")
@RestController
@RequestMapping("/app/evaluate")
public class AppEvaluateController {

    @Resource
    private EvaluateService evaluateService;

    /**
     * 保存
     */
    @Login
    @Operation(summary = "保存")
    @PostMapping("save")
    public Result<Void> save(@RequestBody @Validated EvaluateSaveBo evaluateSaveBo) {
        evaluateService.saveInfo(evaluateSaveBo);
        return Result.success();
    }

    /**
     * 列表
     */
    @Operation(summary = "列表")
    @ApiResponse(content = @Content(schema = @Schema(implementation = EvaluateVo.class)))
    @PostMapping("page")
    public Result<IPage<EvaluateVo>> page(@RequestBody @Validated EvaluatePageBo evaluatePageBo) {
        IPage<EvaluateVo> voIPage = evaluateService.pageInfo(evaluatePageBo);
        return Result.success(voIPage);
    }

    /**
     * 信息
     */
    @Operation(summary = "信息")
    @ApiResponse(content = @Content(schema = @Schema(implementation = EvaluateVo.class)))
    @PostMapping("info")
    public Result<EvaluateVo> info(@RequestBody @Validated EvaluateInfoBo evaluateInfoBo) {
        EvaluateVo vo = evaluateService.info(evaluateInfoBo);
        return Result.success(vo);
    }

    /**
     * 更新
     */
    @Operation(summary = "更新")
    @PostMapping("update")
    public Result<Void> update(@RequestBody @Validated EvaluateUpdateBo evaluateUpdateBo) {
        evaluateService.updateInfo(evaluateUpdateBo);
        return Result.success();
    }

    /**
     * 删除
     */
    @Operation(summary = "删除")
    @PostMapping("delete")
    public Result<Void> delete(@RequestBody @Validated EvaluateInfoBo evaluateInfoBo) {
        evaluateService.delete(evaluateInfoBo);
        return Result.success();
    }
}
