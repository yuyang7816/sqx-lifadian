package com.sqx.app.shop.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.app.shop.domain.bo.*;
import com.sqx.app.shop.domain.entity.ShopInfo;
import com.sqx.app.shop.domain.vo.ShopInfoVo;
import com.sqx.app.shop.service.ShopInfoService;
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
 * 店铺信息 前端控制器
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-06-26 14:27:01
 */
@Tag(name = "用户端-店铺信息", description = "用户端-店铺信息")
@RestController
@RequestMapping("/app/shopInfo")
public class AppShopInfoController {

    @Resource
    private ShopInfoService shopInfoService;

    /**
     * 信息
     */
    @Operation(summary = "信息")
    @ApiResponse(content = @Content(schema = @Schema(implementation = ShopInfoVo.class)))
    @PostMapping("info")
    public Result<ShopInfoVo> info(@RequestBody @Validated ShopInfoInfoBo shopInfoInfoBo) {
        ShopInfoVo vo = shopInfoService.info(shopInfoInfoBo);
        return Result.success(vo);
    }

    /**
     * 列表
     */
    @Operation(summary = "列表")
    @ApiResponse(content = @Content(schema = @Schema(implementation = ShopInfoVo.class)))
    @PostMapping("page")
    public Result<IPage<ShopInfoVo>> page(@RequestBody @Validated ShopInfoPageBo shopInfoPageBo) {
        IPage<ShopInfoVo> voIPage = shopInfoService.pageInfo(shopInfoPageBo);
        return Result.success(voIPage);
    }

    @Login
    @Operation(summary = "更新")
    @PostMapping("update")
    public Result<Void> update(@RequestBody @Validated ShopInfoUpdateBo shopInfoUpdateBo) {
        shopInfoUpdateBo.setUserId(UserContextHolder.getAppUserId());
        shopInfoService.updateInfo(shopInfoUpdateBo);
        return Result.success();
    }

    @Operation(summary = "获取距离最近的门店")
    @ApiResponse(content = @Content(schema = @Schema(implementation = ShopInfoVo.class)))
    @PostMapping("near")
    public Result<ShopInfoVo> near(@RequestBody @Validated ShopInfoNearBo shopInfoNearBo) {
        ShopInfoVo shopInfoVo = shopInfoService.near(shopInfoNearBo);
        return Result.success(shopInfoVo);
    }

    @Login
    @Operation(summary = "店铺加盟申请")
    @PostMapping("apply")
    public Result<Void> apply(@RequestBody @Validated ShopInfoApplyBo shopInfoApplyBo) {
        shopInfoApplyBo.setUserId(UserContextHolder.getAppUserId());
        shopInfoService.apply(shopInfoApplyBo);
        return Result.success();
    }

    @Login
    @Operation(summary = "我的店铺")
    @GetMapping("myShop")
    public Result<ShopInfo> myShop() {
        ShopInfo shopInfo = shopInfoService.myShop();
        return Result.success(shopInfo);
    }

    @Operation(summary = "更新状态")
    @PostMapping("updateStatus")
    public Result<Void> updateStatus(@RequestBody @Validated ShopInfoUpdateStatusBo shopInfoUpdateStatusBo) {
        shopInfoUpdateStatusBo.setUserId(UserContextHolder.getAppUserId());
        shopInfoService.updateStatus(shopInfoUpdateStatusBo);
        return Result.success();
    }
}
