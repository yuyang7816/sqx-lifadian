package com.sqx.app.vip.info.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.app.vip.info.domain.bo.VipInfoInfoBo;
import com.sqx.app.vip.info.domain.bo.VipInfoPageBo;
import com.sqx.app.vip.info.domain.bo.VipInfoSaveBo;
import com.sqx.app.vip.info.domain.bo.VipInfoUpdateBo;
import com.sqx.app.vip.info.domain.vo.VipInfoVo;
import com.sqx.app.vip.info.service.VipInfoService;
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
 * 会员信息 前端控制器
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-07-08 11:19:32
 */
@Tag(name = "用户端-会员信息", description = "用户端-会员信息")
@RestController
@RequestMapping("/app/vipInfo")
public class AppVipInfoController {

    @Resource
    private VipInfoService vipInfoService;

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

    @Operation(summary = "列表(不分页)")
    @ApiResponse(content = @Content(schema = @Schema(implementation = VipInfoVo.class)))
    @GetMapping("list")
    public Result<List<VipInfoVo>> list() {
        List<VipInfoVo> voList = vipInfoService.listInfo();
        return Result.success(voList);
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
}
