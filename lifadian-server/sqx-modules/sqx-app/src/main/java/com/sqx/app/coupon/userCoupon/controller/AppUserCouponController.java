package com.sqx.app.coupon.userCoupon.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.app.coupon.userCoupon.domain.bo.UserCouponInfoBo;
import com.sqx.app.coupon.userCoupon.domain.bo.UserCouponPageBo;
import com.sqx.app.coupon.userCoupon.domain.bo.UserCouponSaveBo;
import com.sqx.app.coupon.userCoupon.domain.bo.UserCouponUpdateBo;
import com.sqx.app.coupon.userCoupon.domain.vo.UserCouponVo;
import com.sqx.app.coupon.userCoupon.service.UserCouponService;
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
 * 用户优惠券表 前端控制器
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-07-07 15:20:20
 */
@Tag(name = "用户端-用户优惠券表", description = "用户端-用户优惠券表")
@RestController
@RequestMapping("/app/userCoupon")
public class AppUserCouponController {

    @Resource
    private UserCouponService userCouponService;

    /**
     * 保存
     */
    @Login
    @Operation(summary = "保存/领取优惠券")
    @PostMapping("save")
    public Result<Void> save(@RequestAttribute("userId") Long userId, @RequestBody @Validated UserCouponSaveBo userCouponSaveBo) {
        userCouponService.saveInfo(userCouponSaveBo);
        return Result.success();
    }

    /**
     * 列表
     */
    @Operation(summary = "列表")
    @ApiResponse(content = @Content(schema = @Schema(implementation = UserCouponVo.class)))
    @PostMapping("page")
    public Result<IPage<UserCouponVo>> page(@RequestBody @Validated UserCouponPageBo userCouponPageBo) {
        IPage<UserCouponVo> voIPage = userCouponService.pageInfo(userCouponPageBo);
        return Result.success(voIPage);
    }

    /**
     * 信息
     */
    @Operation(summary = "信息")
    @ApiResponse(content = @Content(schema = @Schema(implementation = UserCouponVo.class)))
    @PostMapping("info")
    public Result<UserCouponVo> info(@RequestBody @Validated UserCouponInfoBo userCouponInfoBo) {
        UserCouponVo vo = userCouponService.info(userCouponInfoBo);
        return Result.success(vo);
    }
}
