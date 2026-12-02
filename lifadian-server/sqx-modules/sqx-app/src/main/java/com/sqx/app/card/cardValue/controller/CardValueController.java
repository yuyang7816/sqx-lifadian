package com.sqx.app.card.cardValue.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.app.card.cardValue.domain.vo.CardValueVo;
import com.sqx.app.card.cardValue.domain.bo.CardValueInfoBo;
import com.sqx.app.card.cardValue.domain.bo.CardValuePageBo;
import com.sqx.app.card.cardValue.domain.bo.CardValueSaveBo;
import com.sqx.app.card.cardValue.domain.bo.CardValueUpdateBo;
import com.sqx.app.card.cardValue.service.CardValueService;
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
 * u礼卡规格 前端控制器
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-07-07 14:06:17
 */
@Tag(name = "管理端-u礼卡规格", description = "管理端-u礼卡规格")
@RestController
@RequestMapping("/admin/cardValue")
public class CardValueController {

    @Resource
    private CardValueService cardValueService;

    /**
     * 保存
     */
    @Operation(summary = "保存")
    @PostMapping("save")
    public Result<Void> save(@RequestBody @Validated CardValueSaveBo cardValueSaveBo) {
        cardValueService.saveInfo(cardValueSaveBo);
        return Result.success();
    }

    /**
     * 列表
     */
    @Operation(summary = "列表")
    @ApiResponse(content = @Content(schema = @Schema(implementation = CardValueVo.class)))
    @PostMapping("page")
    public Result<IPage<CardValueVo>> page(@RequestBody @Validated CardValuePageBo cardValuePageBo) {
        IPage<CardValueVo> voIPage = cardValueService.pageInfo(cardValuePageBo);
        return Result.success(voIPage);
    }

    /**
     * 信息
     */
    @Operation(summary = "信息")
    @ApiResponse(content = @Content(schema = @Schema(implementation = CardValueVo.class)))
    @PostMapping("info")
    public Result<CardValueVo> info(@RequestBody @Validated CardValueInfoBo cardValueInfoBo) {
        CardValueVo vo = cardValueService.info(cardValueInfoBo);
        return Result.success(vo);
    }

    /**
     * 更新
     */
    @Operation(summary = "更新")
    @PostMapping("update")
    public Result<Void> update(@RequestBody @Validated CardValueUpdateBo cardValueUpdateBo) {
        cardValueService.updateInfo(cardValueUpdateBo);
        return Result.success();
    }

    /**
     * 删除
     */
    @Operation(summary = "删除")
    @PostMapping("delete")
    public Result<Void> delete(@RequestBody @Validated CardValueInfoBo cardValueInfoBo) {
        cardValueService.delete(cardValueInfoBo);
        return Result.success();
    }
}
