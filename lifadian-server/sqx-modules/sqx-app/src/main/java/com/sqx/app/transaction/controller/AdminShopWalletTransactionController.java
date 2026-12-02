package com.sqx.app.transaction.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.app.transaction.domain.vo.ShopWalletTransactionVo;
import com.sqx.app.transaction.domain.bo.ShopWalletTransactionInfoBo;
import com.sqx.app.transaction.domain.bo.ShopWalletTransactionPageBo;
import com.sqx.app.transaction.domain.bo.ShopWalletTransactionSaveBo;
import com.sqx.app.transaction.domain.bo.ShopWalletTransactionUpdateBo;
import com.sqx.app.transaction.service.ShopWalletTransactionService;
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
 * 店铺金额交易详情 前端控制器
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2026-01-26 13:55:04
 */
@Tag(name = "管理端-店铺金额交易详情", description = "管理端-店铺金额交易详情")
@RestController
@RequestMapping("/admin/shopWalletTransaction")
public class AdminShopWalletTransactionController {

    @Resource
    private ShopWalletTransactionService shopWalletTransactionService;

    /**
     * 保存
     */
    @Operation(summary = "保存")
    @PostMapping("save")
    public Result<Void> save(@RequestBody @Validated ShopWalletTransactionSaveBo shopWalletTransactionSaveBo) {
        shopWalletTransactionService.saveInfo(shopWalletTransactionSaveBo);
        return Result.success();
    }

    /**
     * 列表
     */
    @Operation(summary = "列表")
    @ApiResponse(content = @Content(schema = @Schema(implementation = ShopWalletTransactionVo.class)))
    @PostMapping("page")
    public Result<IPage<ShopWalletTransactionVo>> page(@RequestBody @Validated ShopWalletTransactionPageBo shopWalletTransactionPageBo) {
        IPage<ShopWalletTransactionVo> voIPage = shopWalletTransactionService.pageInfo(shopWalletTransactionPageBo);
        return Result.success(voIPage);
    }

    /**
     * 信息
     */
    @Operation(summary = "信息")
    @ApiResponse(content = @Content(schema = @Schema(implementation = ShopWalletTransactionVo.class)))
    @PostMapping("info")
    public Result<ShopWalletTransactionVo> info(@RequestBody @Validated ShopWalletTransactionInfoBo shopWalletTransactionInfoBo) {
        ShopWalletTransactionVo vo = shopWalletTransactionService.info(shopWalletTransactionInfoBo);
        return Result.success(vo);
    }

    /**
     * 更新
     */
    @Operation(summary = "更新")
    @PostMapping("update")
    public Result<Void> update(@RequestBody @Validated ShopWalletTransactionUpdateBo shopWalletTransactionUpdateBo) {
        shopWalletTransactionService.updateInfo(shopWalletTransactionUpdateBo);
        return Result.success();
    }

    /**
     * 删除
     */
    @Operation(summary = "删除")
    @PostMapping("delete")
    public Result<Void> delete(@RequestBody @Validated ShopWalletTransactionInfoBo shopWalletTransactionInfoBo) {
        shopWalletTransactionService.delete(shopWalletTransactionInfoBo);
        return Result.success();
    }
}
