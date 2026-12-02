package com.sqx.app.statistics.controller;

import com.alipay.api.domain.Shop;
import com.alipay.api.domain.ShopVO;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.app.statistics.domain.*;
import com.sqx.app.statistics.service.StatisticsService;
import com.sqx.common.core.domain.Result;
import com.sqx.common.shiro.app.annotation.Login;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

/**
 * @author chengming
 * @since 2025/9/12
 */
@Tag(name = "管理端-统计", description = "管理端-统计")
@RestController
@RequestMapping("/admin/statistics")
public class AdminStatisticsController {

    @Resource
    private StatisticsService statisticsService;

    @Operation(summary = "首页统计")
    @GetMapping("indexStatistics")
    public Result<IndexStatisticsVo> indexStatistics() {
        IndexStatisticsVo vo = statisticsService.indexStatistics();
        return Result.success(vo);
    }

    @Operation(summary = "用户分析")
    @PostMapping("userStatistics")
    public Result<UserStatisticsVo> userStatistics(@RequestBody StatisticsBo statisticsBo) {
        UserStatisticsVo vo = statisticsService.userStatistics(statisticsBo);
        return Result.success(vo);
    }

    @Operation(summary = "支付统计")
    @PostMapping("payStatistics")
    public Result<PayStatisticsVo> payStatistics(@RequestBody StatisticsBo statisticsBo) {
        PayStatisticsVo vo = statisticsService.payStatistics(statisticsBo);
        return Result.success(vo);
    }

    @Operation(summary = "支付记录")
    @PostMapping("payDetailPage")
    public Result<IPage<PayDetailsVo>> payDetailPage(@RequestBody PayDetailsPageBo payDetailsPageBo) {
        IPage<PayDetailsVo> voIPage = statisticsService.payDetailPage(payDetailsPageBo);
        return Result.success(voIPage);
    }

    @Operation(summary = "理发师服务管理")
    @GetMapping("hairdresserService")
    public Result<HairdresserServiceVO> hairdresserService(@RequestParam("userId") Long userId) {
        HairdresserServiceVO vo = statisticsService.hairdresserService(userId);
        return Result.success(vo);
    }

    @Operation(summary = "理发师今日服务")
    @GetMapping("hairdresserToday")
    public Result<List<HairdresserTodayVO>> hairdresserToday(@RequestParam("userId") Long userId) {
        List<HairdresserTodayVO> voList = statisticsService.hairdresserToday(userId);
        return Result.success(voList);
    }

    @Operation(summary = "店铺收益")
    @GetMapping("shopProfit")
    public Result<ShopProfitVO> shopProfit(@RequestParam("shopId") Long shopId) {
        ShopProfitVO vo = statisticsService.shopProfit(shopId);
        return Result.success(vo);
    }

    @Operation(summary = "提现统计")
    @PostMapping("withdrawStatistics")
    public Result<WithdrawStatisticsVo> withdrawStatistics(@RequestBody StatisticsBo statisticsBo) {
        WithdrawStatisticsVo vo = statisticsService.withdrawStatistics(statisticsBo);
        return Result.success(vo);
    }

    @Operation(summary = "待审核统计")
    @PostMapping("examineStatistics")
    public Result<ExamineStatisticsVO> examineStatistics() {
        ExamineStatisticsVO vo = statisticsService.examineStatistics();
        return Result.success(vo);
    }

    @Operation(summary = "订单折线图")
    @PostMapping("orderLine")
    public Result<OrderLineVO> orderLine(@RequestBody LineStatisticsBO lineStatisticsBO) {
        OrderLineVO vo = statisticsService.orderLine(lineStatisticsBO);
        return Result.success(vo);
    }

    @Operation(summary = "用户增长折线图")
    @PostMapping("userLine")
    public Result<UserLineVO> userLine(@RequestBody LineStatisticsBO lineStatisticsBO) {
        UserLineVO vo = statisticsService.userLine(lineStatisticsBO);
        return Result.success(vo);
    }

    @Operation(summary = "优惠券统计")
    @PostMapping("couponStatistics")
    public Result<CouponStatisticsVO> couponStatistics(@RequestBody StatisticsBo statisticsBo) {
        CouponStatisticsVO vo = statisticsService.couponStatistics(statisticsBo);
        return Result.success(vo);
    }

    @Operation(summary = "订单统计")
    @PostMapping("orderStatistics")
    public Result<OrderStatisticsVO> orderStatistics(@RequestBody StatisticsBo statisticsBo) {
        OrderStatisticsVO vo = statisticsService.orderStatistics(statisticsBo);
        return Result.success(vo);
    }
}
