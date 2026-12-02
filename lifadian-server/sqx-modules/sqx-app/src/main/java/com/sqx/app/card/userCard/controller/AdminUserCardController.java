package com.sqx.app.card.userCard.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.app.card.userCard.domain.vo.UserCardVo;
import com.sqx.app.card.userCard.domain.bo.UserCardInfoBo;
import com.sqx.app.card.userCard.domain.bo.UserCardPageBo;
import com.sqx.app.card.userCard.domain.bo.UserCardSaveBo;
import com.sqx.app.card.userCard.domain.bo.UserCardUpdateBo;
import com.sqx.app.card.userCard.service.UserCardService;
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
 * 用户u礼卡 前端控制器
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-07-07 14:33:04
 */
@Tag(name = "管理端-用户u礼卡", description = "管理端-用户u礼卡")
@RestController
@RequestMapping("/admin/userCard")
public class AdminUserCardController {

    @Resource
    private UserCardService userCardService;

    /**
     * 保存
     */
    @Operation(summary = "保存")
    @PostMapping("save")
    public Result<Void> save(@RequestBody @Validated UserCardSaveBo userCardSaveBo) {
        userCardService.saveInfo(userCardSaveBo);
        return Result.success();
    }

    /**
     * 列表
     */
    @Operation(summary = "列表")
    @ApiResponse(content = @Content(schema = @Schema(implementation = UserCardVo.class)))
    @PostMapping("page")
    public Result<IPage<UserCardVo>> page(@RequestBody @Validated UserCardPageBo userCardPageBo) {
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

    /**
     * 更新
     */
    @Operation(summary = "更新")
    @PostMapping("update")
    public Result<Void> update(@RequestBody @Validated UserCardUpdateBo userCardUpdateBo) {
        userCardService.updateInfo(userCardUpdateBo);
        return Result.success();
    }

    /**
     * 删除
     */
    @Operation(summary = "删除")
    @PostMapping("delete")
    public Result<Void> delete(@RequestBody @Validated UserCardInfoBo userCardInfoBo) {
        userCardService.delete(userCardInfoBo);
        return Result.success();
    }
}
