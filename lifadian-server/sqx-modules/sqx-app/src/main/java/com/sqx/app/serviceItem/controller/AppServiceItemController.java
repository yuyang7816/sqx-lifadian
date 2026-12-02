package com.sqx.app.serviceItem.controller;

import com.alipay.api.domain.Shop;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.app.serviceItem.domain.bo.*;
import com.sqx.app.serviceItem.domain.vo.ServiceItemVo;
import com.sqx.app.serviceItem.domain.vo.ShopServiceItemCountVO;
import com.sqx.app.serviceItem.service.ServiceItemService;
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
 * 服务项目 前端控制器
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-06-27 09:46:43
 */
@Tag(name = "用户端-服务项目", description = "用户端-服务项目")
@RestController
@RequestMapping("/app/serviceItem")
public class AppServiceItemController {

    @Resource
    private ServiceItemService serviceItemService;


    @Operation(summary = "保存")
    @PostMapping("save")
    public Result<Void> save(@RequestBody @Validated ServiceItemSaveBo serviceItemSaveBo) {
        serviceItemService.saveInfo(serviceItemSaveBo);
        return Result.success();
    }

    @Operation(summary = "更新")
    @PostMapping("update")
    public Result<Void> update(@RequestBody @Validated ServiceItemUpdateBo serviceItemUpdateBo) {
        serviceItemService.updateInfo(serviceItemUpdateBo);
        return Result.success();
    }

    /**
     * 列表
     */
    @Operation(summary = "列表")
    @ApiResponse(content = @Content(schema = @Schema(implementation = ServiceItemVo.class)))
    @PostMapping("page")
    public Result<IPage<ServiceItemVo>> page(@RequestBody @Validated ServiceItemPageBo serviceItemPageBo) {
        IPage<ServiceItemVo> voIPage = serviceItemService.pageInfo(serviceItemPageBo);
        return Result.success(voIPage);
    }

    /**
     * 信息
     */
    @Operation(summary = "信息")
    @ApiResponse(content = @Content(schema = @Schema(implementation = ServiceItemVo.class)))
    @PostMapping("info")
    public Result<ServiceItemVo> info(@RequestBody @Validated ServiceItemInfoBo serviceItemInfoBo) {
        ServiceItemVo vo = serviceItemService.info(serviceItemInfoBo);
        return Result.success(vo);
    }

    @Operation(summary = "上下架")
    @PostMapping("updateStatus")
    public Result<Void> updateStatus(@RequestBody @Validated ServiceItemUpdateStatusBo serviceItemUpdateStatusBo) {
        serviceItemService.updateStatus(serviceItemUpdateStatusBo);
        return Result.success();
    }

    @Operation(summary = "删除")
    @PostMapping("delete")
    public Result<Void> delete(@RequestBody @Validated ServiceItemInfoBo serviceItemInfoBo) {
        serviceItemService.delete(serviceItemInfoBo);
        return Result.success();
    }

    @Operation(summary = "店铺服务统计")
    @GetMapping("shopServiceItemCount")
    public Result<List<ShopServiceItemCountVO>> shopServiceItemCount(@RequestParam("shopId") Long shopId) {
        List<ShopServiceItemCountVO> voList = serviceItemService.shopServiceItemCount(shopId);
        return Result.success(voList);
    }
}
