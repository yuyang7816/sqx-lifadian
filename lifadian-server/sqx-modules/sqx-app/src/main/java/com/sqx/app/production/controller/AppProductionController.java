package com.sqx.app.production.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.app.production.domain.bo.ProductionInfoBo;
import com.sqx.app.production.domain.bo.ProductionPageBo;
import com.sqx.app.production.domain.bo.ProductionSaveBo;
import com.sqx.app.production.domain.bo.ProductionUpdateBo;
import com.sqx.app.production.domain.vo.ProductionVo;
import com.sqx.app.production.service.ProductionService;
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
 * 作品 前端控制器
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-06-26 16:06:51
 */
@Tag(name = "用户端-作品", description = "用户端-作品")
@RestController
@RequestMapping("/app/production")
public class AppProductionController {

    @Resource
    private ProductionService productionService;

    /**
     * 列表
     */
    @Operation(summary = "列表")
    @ApiResponse(content = @Content(schema = @Schema(implementation = ProductionVo.class)))
    @PostMapping("page")
    public Result<IPage<ProductionVo>> page(@RequestBody @Validated ProductionPageBo productionPageBo) {
        IPage<ProductionVo> voIPage = productionService.pageInfo(productionPageBo);
        return Result.success(voIPage);
    }

    /**
     * 信息
     */
    @Operation(summary = "信息")
    @ApiResponse(content = @Content(schema = @Schema(implementation = ProductionVo.class)))
    @PostMapping("info")
    public Result<ProductionVo> info(@RequestBody @Validated ProductionInfoBo productionInfoBo) {
        ProductionVo vo = productionService.info(productionInfoBo);
        return Result.success(vo);
    }
}
