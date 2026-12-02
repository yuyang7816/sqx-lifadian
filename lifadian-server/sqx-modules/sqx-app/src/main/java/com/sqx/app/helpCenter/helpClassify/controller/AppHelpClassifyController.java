package com.sqx.app.helpCenter.helpClassify.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.app.helpCenter.helpClassify.domain.bo.HelpClassifyInfoBo;
import com.sqx.app.helpCenter.helpClassify.domain.bo.HelpClassifyPageBo;
import com.sqx.app.helpCenter.helpClassify.domain.bo.HelpClassifySaveBo;
import com.sqx.app.helpCenter.helpClassify.domain.bo.HelpClassifyUpdateBo;
import com.sqx.app.helpCenter.helpClassify.domain.vo.HelpClassifyVo;
import com.sqx.app.helpCenter.helpClassify.service.HelpClassifyService;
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
import java.util.List;

/**
 *  前端控制器
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-07-04 10:22:53
 */
@Tag(name = "用户端-帮助中心分类", description = "用户端-帮助中心分类")
@RestController
@RequestMapping("/app/helpClassify")
public class AppHelpClassifyController {

    @Resource
    private HelpClassifyService helpClassifyService;

    /**
     * 列表
     */
    @Operation(summary = "列表")
    @ApiResponse(content = @Content(schema = @Schema(implementation = HelpClassifyVo.class)))
    @PostMapping("list")
    public Result<List<HelpClassifyVo>> list() {
        List<HelpClassifyVo> voList = helpClassifyService.listInfo();
        return Result.success(voList);
    }
}
