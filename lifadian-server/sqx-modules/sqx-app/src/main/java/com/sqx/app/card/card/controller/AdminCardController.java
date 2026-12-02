package com.sqx.app.card.card.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.app.card.card.domain.vo.CardVo;
import com.sqx.app.card.card.domain.bo.CardInfoBo;
import com.sqx.app.card.card.domain.bo.CardPageBo;
import com.sqx.app.card.card.domain.bo.CardSaveBo;
import com.sqx.app.card.card.domain.bo.CardUpdateBo;
import com.sqx.app.card.card.service.CardService;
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
 * u礼卡 前端控制器
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-07-07 14:03:51
 */
@Tag(name = "管理端-u礼卡", description = "管理端-u礼卡")
@RestController
@RequestMapping("/admin/card")
public class AdminCardController {

    @Resource
    private CardService cardService;

    /**
     * 保存
     */
    @Operation(summary = "保存")
    @PostMapping("save")
    public Result<Void> save(@RequestBody @Validated CardSaveBo cardSaveBo) {
        cardService.saveInfo(cardSaveBo);
        return Result.success();
    }

    /**
     * 列表
     */
    @Operation(summary = "列表")
    @ApiResponse(content = @Content(schema = @Schema(implementation = CardVo.class)))
    @PostMapping("page")
    public Result<IPage<CardVo>> page(@RequestBody @Validated CardPageBo cardPageBo) {
        IPage<CardVo> voIPage = cardService.pageInfo(cardPageBo);
        return Result.success(voIPage);
    }

    /**
     * 信息
     */
    @Operation(summary = "信息")
    @ApiResponse(content = @Content(schema = @Schema(implementation = CardVo.class)))
    @PostMapping("info")
    public Result<CardVo> info(@RequestBody @Validated CardInfoBo cardInfoBo) {
        CardVo vo = cardService.info(cardInfoBo);
        return Result.success(vo);
    }

    /**
     * 更新
     */
    @Operation(summary = "更新")
    @PostMapping("update")
    public Result<Void> update(@RequestBody @Validated CardUpdateBo cardUpdateBo) {
        cardService.updateInfo(cardUpdateBo);
        return Result.success();
    }

    /**
     * 删除
     */
    @Operation(summary = "删除")
    @PostMapping("delete")
    public Result<Void> delete(@RequestBody @Validated CardInfoBo cardInfoBo) {
        cardService.delete(cardInfoBo);
        return Result.success();
    }
}
