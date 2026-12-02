package com.sqx.app.hairdresserItem.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.app.hairdresserItem.domain.vo.HairdresserItemVo;
import com.sqx.app.hairdresserItem.domain.bo.HairdresserItemInfoBo;
import com.sqx.app.hairdresserItem.domain.bo.HairdresserItemPageBo;
import com.sqx.app.hairdresserItem.domain.bo.HairdresserItemSaveBo;
import com.sqx.app.hairdresserItem.domain.bo.HairdresserItemUpdateBo;
import com.sqx.app.hairdresserItem.service.HairdresserItemService;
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
 * 发型师服务项目 前端控制器
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-06-27 09:48:24
 */
@Tag(name = "管理端-发型师服务项目", description = "管理端-发型师服务项目")
@RestController
@RequestMapping("/admin/hairdresserItem")
public class AdminHairdresserItemController {

    @Resource
    private HairdresserItemService hairdresserItemService;

    /**
     * 保存
     */
    @Operation(summary = "保存")
    @PostMapping("save")
    public Result<Void> save(@RequestBody @Validated HairdresserItemSaveBo hairdresserItemSaveBo) {
        hairdresserItemService.saveInfo(hairdresserItemSaveBo);
        return Result.success();
    }

    /**
     * 列表
     */
    @Operation(summary = "列表")
    @ApiResponse(content = @Content(schema = @Schema(implementation = HairdresserItemVo.class)))
    @PostMapping("page")
    public Result<IPage<HairdresserItemVo>> page(@RequestBody @Validated HairdresserItemPageBo hairdresserItemPageBo) {
        IPage<HairdresserItemVo> voIPage = hairdresserItemService.pageInfo(hairdresserItemPageBo);
        return Result.success(voIPage);
    }

    /**
     * 信息
     */
    @Operation(summary = "信息")
    @ApiResponse(content = @Content(schema = @Schema(implementation = HairdresserItemVo.class)))
    @PostMapping("info")
    public Result<HairdresserItemVo> info(@RequestBody @Validated HairdresserItemInfoBo hairdresserItemInfoBo) {
        HairdresserItemVo vo = hairdresserItemService.info(hairdresserItemInfoBo);
        return Result.success(vo);
    }

    /**
     * 更新
     */
    @Operation(summary = "更新")
    @PostMapping("update")
    public Result<Void> update(@RequestBody @Validated HairdresserItemUpdateBo hairdresserItemUpdateBo) {
        hairdresserItemService.updateInfo(hairdresserItemUpdateBo);
        return Result.success();
    }

    /**
     * 删除
     */
    @Operation(summary = "删除")
    @PostMapping("delete")
    public Result<Void> delete(@RequestBody @Validated HairdresserItemInfoBo hairdresserItemInfoBo) {
        hairdresserItemService.delete(hairdresserItemInfoBo);
        return Result.success();
    }
}
