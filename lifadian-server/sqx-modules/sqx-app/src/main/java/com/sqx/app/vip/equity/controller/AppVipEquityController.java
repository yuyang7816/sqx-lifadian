package com.sqx.app.vip.equity.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.app.vip.equity.domain.bo.VipEquityInfoBo;
import com.sqx.app.vip.equity.domain.bo.VipEquityPageBo;
import com.sqx.app.vip.equity.domain.bo.VipEquitySaveBo;
import com.sqx.app.vip.equity.domain.bo.VipEquityUpdateBo;
import com.sqx.app.vip.equity.domain.vo.VipEquityVo;
import com.sqx.app.vip.equity.service.VipEquityService;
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
 * 会员权益 前端控制器
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-07-08 11:24:38
 */
@Tag(name = "用户端-会员权益", description = "用户端-会员权益")
@RestController
@RequestMapping("/app/vipEquity")
public class AppVipEquityController {

    @Resource
    private VipEquityService vipEquityService;

    /**
     * 列表
     */
    @Operation(summary = "列表")
    @ApiResponse(content = @Content(schema = @Schema(implementation = VipEquityVo.class)))
    @PostMapping("page")
    public Result<IPage<VipEquityVo>> page(@RequestBody @Validated VipEquityPageBo vipEquityPageBo) {
        IPage<VipEquityVo> voIPage = vipEquityService.pageInfo(vipEquityPageBo);
        return Result.success(voIPage);
    }

    /**
     * 列表 (不分页)
     */
    @Operation(summary = "列表 (不分页)")
    @ApiResponse(content = @Content(schema = @Schema(implementation = VipEquityVo.class)))
    @GetMapping("list")
    public Result<List<VipEquityVo>> list() {
        List<VipEquityVo> voList = vipEquityService.listInfo();
        return Result.success(voList);
    }

    /**
     * 信息
     */
    @Operation(summary = "信息")
    @ApiResponse(content = @Content(schema = @Schema(implementation = VipEquityVo.class)))
    @PostMapping("info")
    public Result<VipEquityVo> info(@RequestBody @Validated VipEquityInfoBo vipEquityInfoBo) {
        VipEquityVo vo = vipEquityService.info(vipEquityInfoBo);
        return Result.success(vo);
    }
}
