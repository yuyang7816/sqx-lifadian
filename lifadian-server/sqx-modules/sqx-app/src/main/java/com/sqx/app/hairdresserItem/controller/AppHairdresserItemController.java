package com.sqx.app.hairdresserItem.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.app.hairdresser.domain.vo.HairdresserVo;
import com.sqx.app.hairdresserItem.domain.bo.*;
import com.sqx.app.hairdresserItem.domain.vo.HairdresserItemVo;
import com.sqx.app.hairdresserItem.service.HairdresserItemService;
import com.sqx.common.core.domain.Result;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

/**
 * 发型师服务项目 前端控制器
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-06-27 09:48:24
 */
@Tag(name = "用户端-发型师服务项目", description = "用户端-发型师服务项目")
@RestController
@RequestMapping("/app/hairdresserItem")
public class AppHairdresserItemController {

    @Resource
    private HairdresserItemService hairdresserItemService;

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

    @Operation(summary = "理发师服务信息")
    @ApiResponse(content = @Content(schema = @Schema(implementation = HairdresserItemVo.class)))
    @PostMapping("hairdresserItem")
    public Result<HairdresserItemVo> hairdresserItem(@RequestBody @Validated HairdresserItemBo hairdresserItemBo) {
        HairdresserItemVo vo = hairdresserItemService.hairdresserItem(hairdresserItemBo);
        return Result.success(vo);
    }

    @Operation(summary = "理发师服务列表")
    @ApiResponse(content = @Content(schema = @Schema(implementation = HairdresserItemVo.class)))
    @GetMapping("hairdresserItemList")
    public Result<List<HairdresserItemVo>> hairdresserItemList(@RequestParam("hairdresserId") Long hairdresserId) {
        List<HairdresserItemVo> voList = hairdresserItemService.hairdresserItemList(hairdresserId);
        return Result.success(voList);
    }
}
