package com.sqx.app.hairdresser.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.app.hairdresser.domain.bo.*;
import com.sqx.app.hairdresser.domain.entity.Hairdresser;
import com.sqx.app.hairdresser.domain.vo.BusyHourBO;
import com.sqx.app.hairdresser.domain.vo.BusyHourVO;
import com.sqx.app.hairdresser.domain.vo.HairdresserVo;
import com.sqx.app.hairdresser.service.HairdresserService;
import com.sqx.common.core.domain.Result;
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
 * 发型师信息 前端控制器
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-06-26 15:54:46
 */
@Tag(name = "用户端-发型师信息", description = "用户端-发型师信息")
@RestController
@RequestMapping("/app/hairdresser")
public class AppHairdresserController {

    @Resource
    private HairdresserService hairdresserService;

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

    @Operation(summary = "更新")
    @PostMapping("update")
    public Result<Void> update(@RequestBody @Validated HairdresserUpdateBo hairdresserUpdateBo) {
        hairdresserService.updateInfo(hairdresserUpdateBo);
        return Result.success();
    }

    /**
     * 服务项目关联的发型师列表
     */
    @Operation(summary = "服务项目关联的发型师列表")
    @ApiResponse(content = @Content(schema = @Schema(implementation = HairdresserVo.class)))
    @PostMapping("pageByItem")
    public Result<IPage<HairdresserVo>> pageByItem(@RequestBody @Validated HairdresserPageByItemBo hairdresserPageByItemBo) {
        IPage<HairdresserVo> voIPage = hairdresserService.pageByItem(hairdresserPageByItemBo);
        return Result.success(voIPage);
    }

    @Operation(summary = "店长添加理发师")
    @PostMapping("save")
    public Result<Void> save(@RequestBody @Validated HairdresserSaveBo hairdresserSaveBo) {
        hairdresserService.save(hairdresserSaveBo);
        return Result.success();
    }

    @Operation(summary = "店铺理发师数量")
    @GetMapping("countShopHairdresser")
    public Result<Long> countShopHairdresser(@RequestParam("shopId") Long shopId) {
        Long num = hairdresserService.countShopHairdresser(shopId);
        return Result.success(num);
    }

    @Operation(summary = "理发师获取信息")
    @GetMapping("hairdresserInfo")
    public Result<HairdresserVo> hairdresserInfo(@RequestParam("userId") Long userId) {
        HairdresserVo vo = hairdresserService.hairdresserInfo(userId);
        return Result.success(vo);
    }

    @Operation(summary = "店长踢出理发师")
    @PostMapping("remove")
    public Result<Void> remove(@RequestBody @Validated HairdresserRemoveBo hairdresserRemoveBo) {
        hairdresserService.remove(hairdresserRemoveBo);
        return Result.success();
    }

    @Operation(summary = "删除")
    @PostMapping("delete")
    public Result<Void> delete(@RequestBody @Validated HairdresserInfoBo hairdresserInfoBo) {
        hairdresserService.delete(hairdresserInfoBo);
        return Result.success();
    }

    @Operation(summary = "修改理发师状态")
    @PostMapping("updateStatus")
    public Result<Void> updateStatus(@RequestBody @Validated HairdresserUpdateStatusBo hairdresserUpdateStatusBo) {
        hairdresserService.updateStatus(hairdresserUpdateStatusBo);
        return Result.success();
    }

    @Operation(summary = "理发师忙时")
    @PostMapping("busyHour")
    public Result<BusyHourVO> busyHour(@RequestBody @Validated BusyHourBO busyHourBO) {
        BusyHourVO vo = hairdresserService.busyHour(busyHourBO);
        return Result.success(vo);
    }
}
