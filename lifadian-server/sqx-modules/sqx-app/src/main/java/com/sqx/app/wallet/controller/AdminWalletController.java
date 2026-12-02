package com.sqx.app.wallet.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.app.wallet.domain.bo.FundDetailBo;
import com.sqx.app.wallet.domain.bo.UserWalletUpdateAmountBo;
import com.sqx.app.wallet.domain.entity.UserMoneyDetails;
import com.sqx.app.wallet.service.WalletService;
import com.sqx.common.core.domain.Result;
import com.sqx.common.shiro.app.annotation.Login;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

/**
 * @author chengming
 * @since 2024/8/1
 */
@Tag(name = "管理端-钱包")
@RestController
@RequestMapping("admin/wallet")
public class AdminWalletController {
    @Resource
    private WalletService walletService;

    @Operation(summary = "资金记录")
    @GetMapping("fundDetail")
    public Result<IPage<UserMoneyDetails>> fundDetail(FundDetailBo fundDetailBo) {
        IPage<UserMoneyDetails> voIPage = walletService.fundDetail(fundDetailBo);
        return Result.success(voIPage);
    }

    @Operation(summary = "修改用户余额")
    @PostMapping("updateAmount")
    public Result<Void> updateAmount(@RequestBody @Validated UserWalletUpdateAmountBo userWalletUpdateAmountBo) {
        walletService.updateAmount(userWalletUpdateAmountBo);
        return Result.success();
    }
}
