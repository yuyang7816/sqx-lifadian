package com.sqx.app.card.userCard.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.app.card.userCard.domain.bo.*;
import com.sqx.app.card.userCard.domain.vo.UserCardVo;
import com.sqx.app.card.userCard.service.UserCardService;
import com.sqx.common.core.domain.Result;
import com.sqx.common.shiro.app.annotation.Login;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

/**
 * 用户u礼卡 前端控制器
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-07-07 14:33:04
 */
@Tag(name = "用户端-用户u礼卡", description = "用户端-用户u礼卡")
@RestController
@RequestMapping("/app/userCard")
public class AppUserCardController {

    @Resource
    private UserCardService userCardService;

    /**
     * 列表
     */
    @Login
    @Operation(summary = "列表")
    @ApiResponse(content = @Content(schema = @Schema(implementation = UserCardVo.class)))
    @PostMapping("page")
    public Result<IPage<UserCardVo>> page(@RequestAttribute("userId") Long userId, @RequestBody @Validated UserCardPageBo userCardPageBo) {
        userCardPageBo.setUserId(userId);
        IPage<UserCardVo> voIPage = userCardService.pageInfo(userCardPageBo);
        return Result.success(voIPage);
    }

    /**
     * 信息
     */
    @Operation(summary = "信息")
    @ApiResponse(content = @Content(schema = @Schema(implementation = UserCardVo.class)))
    @PostMapping("info")
    public Result<UserCardVo> info(@RequestBody @Validated UserCardInfoBo userCardInfoBo) {
        UserCardVo vo = userCardService.info(userCardInfoBo);
        return Result.success(vo);
    }

    @Login
    @Operation(summary = "赠送")
    @PostMapping("give")
    public Result<Void> give(@RequestAttribute("userId") Long userId, @RequestBody @Validated UserCardGiveBo userCardGiveBo) {
        userCardGiveBo.setUserId(userId);
        userCardService.give(userCardGiveBo);
        return Result.success();
    }

    @Login
    @Operation(summary = "领取u礼卡")
    @PostMapping("receive")
    public Result<Void> receive(@RequestAttribute("userId") Long userId, @RequestBody @Validated UserCardReceiveBo userCardReceiveBo) {
        userCardReceiveBo.setUserId(userId);
        userCardService.receive(userCardReceiveBo);
        return Result.success();
    }

    @Login
    @Operation(summary = "绑定")
    @PostMapping("bind")
    public Result<Void> bind(@RequestAttribute("userId") Long userId, @RequestBody @Validated UserCardBindBo userCardBindBo) {
        userCardBindBo.setUserId(userId);
        userCardService.bind(userCardBindBo);
        return Result.success();
    }

}
