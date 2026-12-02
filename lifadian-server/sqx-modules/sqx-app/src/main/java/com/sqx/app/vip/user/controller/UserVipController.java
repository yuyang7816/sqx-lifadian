package com.sqx.app.vip.user.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.app.vip.user.domain.vo.UserVipVo;
import com.sqx.app.vip.user.domain.bo.UserVipInfoBo;
import com.sqx.app.vip.user.domain.bo.UserVipPageBo;
import com.sqx.app.vip.user.domain.bo.UserVipSaveBo;
import com.sqx.app.vip.user.domain.bo.UserVipUpdateBo;
import com.sqx.app.vip.user.service.UserVipService;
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
 * 用户会员 前端控制器
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-07-08 11:22:43
 */
@Tag(name = "管理端-用户会员", description = "管理端-用户会员")
@RestController
@RequestMapping("/admin/userVip")
public class UserVipController {

    @Resource
    private UserVipService userVipService;

    /**
     * 保存
     */
    @Operation(summary = "保存")
    @PostMapping("save")
    public Result<Void> save(@RequestBody @Validated UserVipSaveBo userVipSaveBo) {
        userVipService.saveInfo(userVipSaveBo);
        return Result.success();
    }

    /**
     * 列表
     */
    @Operation(summary = "列表")
    @ApiResponse(content = @Content(schema = @Schema(implementation = UserVipVo.class)))
    @PostMapping("page")
    public Result<IPage<UserVipVo>> page(@RequestBody @Validated UserVipPageBo userVipPageBo) {
        IPage<UserVipVo> voIPage = userVipService.pageInfo(userVipPageBo);
        return Result.success(voIPage);
    }

    /**
     * 信息
     */
    @Operation(summary = "信息")
    @ApiResponse(content = @Content(schema = @Schema(implementation = UserVipVo.class)))
    @PostMapping("info")
    public Result<UserVipVo> info(@RequestBody @Validated UserVipInfoBo userVipInfoBo) {
        UserVipVo vo = userVipService.info(userVipInfoBo);
        return Result.success(vo);
    }

    /**
     * 更新
     */
    @Operation(summary = "更新")
    @PostMapping("update")
    public Result<Void> update(@RequestBody @Validated UserVipUpdateBo userVipUpdateBo) {
        userVipService.updateInfo(userVipUpdateBo);
        return Result.success();
    }

    /**
     * 删除
     */
    @Operation(summary = "删除")
    @PostMapping("delete")
    public Result<Void> delete(@RequestBody @Validated UserVipInfoBo userVipInfoBo) {
        userVipService.delete(userVipInfoBo);
        return Result.success();
    }
}
