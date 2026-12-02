package com.sqx.app.vip.info.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.app.vip.info.domain.vo.VipInfoVo;
import com.sqx.app.vip.info.domain.bo.VipInfoInfoBo;
import com.sqx.app.vip.info.domain.bo.VipInfoPageBo;
import com.sqx.app.vip.info.domain.bo.VipInfoSaveBo;
import com.sqx.app.vip.info.domain.bo.VipInfoUpdateBo;
import com.sqx.app.vip.info.service.VipInfoService;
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
 * 会员信息 前端控制器
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-07-08 11:19:32
 */
@Tag(name = "管理端-会员信息", description = "管理端-会员信息")
@RestController
@RequestMapping("/admin/vipInfo")
public class AdminVipInfoController {

    @Resource
    private VipInfoService vipInfoService;

    /**
     * 保存
     */
    @Operation(summary = "保存")
    @PostMapping("save")
    public Result<Void> save(@RequestBody @Validated VipInfoSaveBo vipInfoSaveBo) {
        vipInfoService.saveInfo(vipInfoSaveBo);
        return Result.success();
    }

    /**
     * 列表
     */
    @Operation(summary = "列表")
    @ApiResponse(content = @Content(schema = @Schema(implementation = VipInfoVo.class)))
    @PostMapping("page")
    public Result<IPage<VipInfoVo>> page(@RequestBody @Validated VipInfoPageBo vipInfoPageBo) {
        IPage<VipInfoVo> voIPage = vipInfoService.pageInfo(vipInfoPageBo);
        return Result.success(voIPage);
    }

    /**
     * 信息
     */
    @Operation(summary = "信息")
    @ApiResponse(content = @Content(schema = @Schema(implementation = VipInfoVo.class)))
    @PostMapping("info")
    public Result<VipInfoVo> info(@RequestBody @Validated VipInfoInfoBo vipInfoInfoBo) {
        VipInfoVo vo = vipInfoService.info(vipInfoInfoBo);
        return Result.success(vo);
    }

    /**
     * 更新
     */
    @Operation(summary = "更新")
    @PostMapping("update")
    public Result<Void> update(@RequestBody @Validated VipInfoUpdateBo vipInfoUpdateBo) {
        vipInfoService.updateInfo(vipInfoUpdateBo);
        return Result.success();
    }

    /**
     * 删除
     */
    @Operation(summary = "删除")
    @PostMapping("delete")
    public Result<Void> delete(@RequestBody @Validated VipInfoInfoBo vipInfoInfoBo) {
        vipInfoService.delete(vipInfoInfoBo);
        return Result.success();
    }
}
