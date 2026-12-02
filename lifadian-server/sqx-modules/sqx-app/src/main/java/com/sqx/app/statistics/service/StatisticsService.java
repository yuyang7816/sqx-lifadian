package com.sqx.app.statistics.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.app.statistics.domain.*;

import java.util.List;

/**
 * @author chengming
 * @since 2025/9/12
 */
public interface StatisticsService {
    UserDataVo userData();

    IndexStatisticsVo indexStatistics();

    UserStatisticsVo userStatistics(StatisticsBo statisticsBo);

    PayStatisticsVo payStatistics(StatisticsBo statisticsBo);

    IPage<PayDetailsVo> payDetailPage(PayDetailsPageBo payDetailsPageBo);

    HairdresserIndexVO hairdresserIndex();

    HairdresserServiceVO hairdresserService(Long userId);

    List<HairdresserTodayVO> hairdresserToday(Long userId);

    ShopProfitVO shopProfit(Long shopId);

    WithdrawStatisticsVo withdrawStatistics(StatisticsBo statisticsBo);

    OrderLineVO orderLine(LineStatisticsBO lineStatisticsBO);

    UserLineVO userLine(LineStatisticsBO lineStatisticsBO);

    ExamineStatisticsVO examineStatistics();

    CouponStatisticsVO couponStatistics(StatisticsBo statisticsBo);

    OrderStatisticsVO orderStatistics(StatisticsBo statisticsBo);
}
