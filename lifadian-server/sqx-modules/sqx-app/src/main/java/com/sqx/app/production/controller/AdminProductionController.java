package com.sqx.app.production.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.app.production.domain.vo.ProductionVo;
import com.sqx.app.production.domain.bo.ProductionInfoBo;
import com.sqx.app.production.domain.bo.ProductionPageBo;
import com.sqx.app.production.domain.bo.ProductionSaveBo;
import com.sqx.app.production.domain.bo.ProductionUpdateBo;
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
@Tag(name = "管理端-作品", description = "管理端-作品")
@RestController
@RequestMapping("/admin/production")
public class AdminProductionController {

    @Resource
    private ProductionService productionService;

    /**
     * 保存
     */
    @Operation(summary = "保存")
    @PostMapping("save")
    public Result<Void> save(@RequestBody @Validated ProductionSaveBo productionSaveBo) {
        productionService.saveInfo(productionSaveBo);
        return Result.success();
    }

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

    /**
     * 更新
     */
    @Operation(summary = "更新")
    @PostMapping("update")
    public Result<Void> update(@RequestBody @Validated ProductionUpdateBo productionUpdateBo) {
        productionService.updateInfo(productionUpdateBo);
        return Result.success();
    }

    /**
     * 删除
     */
    @Operation(summary = "删除")
    @PostMapping("delete")
    public Result<Void> delete(@RequestBody @Validated ProductionInfoBo productionInfoBo) {
        productionService.delete(productionInfoBo);
        return Result.success();
    }
}
