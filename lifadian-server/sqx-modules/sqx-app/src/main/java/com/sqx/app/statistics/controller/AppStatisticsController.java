package com.sqx.app.statistics.controller;

import com.sqx.app.hairdresser.domain.vo.HairdresserVo;
import com.sqx.app.hairdresser.service.HairdresserService;
import com.sqx.app.statistics.domain.*;
import com.sqx.app.statistics.service.StatisticsService;
import com.sqx.app.transaction.db.service.IShopWalletTransactionService;
import com.sqx.common.core.domain.Result;
import com.sqx.common.shiro.app.annotation.Login;
import com.sqx.common.shiro.utils.UserContextHolder;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.List;

/**
 * @author chengming
 * @since 2025/9/12
 */
@Tag(name = "用户端-统计", description = "用户端-统计")
@RestController
@RequestMapping("/app/statistics")
public class AppStatisticsController {

    @Resource
    private StatisticsService statisticsService;

    @Login
    @Operation(description = "用户数据")
    @GetMapping("userData")
    public Result<UserDataVo> userData() {
        UserDataVo userDataVo = statisticsService.userData();
        return Result.success(userDataVo);
    }

    @Login
    @Operation(summary = "理发师首页数据")
    @GetMapping("hairdresserIndex")
    public Result<HairdresserIndexVO> hairdresserIndex() {
        HairdresserIndexVO hairdresserIndexVO = statisticsService.hairdresserIndex();
        return Result.success(hairdresserIndexVO);
    }

    @Login
    @Operation(summary = "理发师服务管理")
    @GetMapping("hairdresserService")
    public Result<HairdresserServiceVO> hairdresserService() {
        Long userId = UserContextHolder.getAppUserId();
        HairdresserServiceVO vo = statisticsService.hairdresserService(userId);
        return Result.success(vo);
    }

    @Login
    @Operation(summary = "理发师今日服务")
    @GetMapping("hairdresserToday")
    public Result<List<HairdresserTodayVO>> hairdresserToday() {
        Long userId = UserContextHolder.getAppUserId();
        List<HairdresserTodayVO> voList = statisticsService.hairdresserToday(userId);
        return Result.success(voList);
    }

    @Operation(summary = "店铺收益")
    @GetMapping("shopProfit")
    public Result<ShopProfitVO> shopProfit(@RequestParam("shopId") Long shopId) {
        ShopProfitVO vo = statisticsService.shopProfit(shopId);
        return Result.success(vo);
    }
}
