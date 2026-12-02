package com.sqx.app.statistics.service.impl;

import com.alipay.api.domain.Shop;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.paypal.orders.Order;
import com.sqx.app.appointment.db.service.IAppointmentService;
import com.sqx.app.appointment.domain.entity.Appointment;
import com.sqx.app.appointment.service.AppointmentService;
import com.sqx.app.base.pay.enums.PlatformEnum;
import com.sqx.app.card.userCard.db.service.IUserCardService;
import com.sqx.app.card.userCard.domain.entity.UserCard;
import com.sqx.app.coupon.userCoupon.db.service.IUserCouponService;
import com.sqx.app.coupon.userCoupon.domain.entity.UserCoupon;
import com.sqx.app.hairdresser.db.service.IHairdresserService;
import com.sqx.app.hairdresser.domain.entity.Hairdresser;
import com.sqx.app.hairdresserApply.db.service.IHairdresserApplyService;
import com.sqx.app.hairdresserApply.domain.entity.HairdresserApply;
import com.sqx.app.order.db.service.IOrderService;
import com.sqx.app.order.domain.entity.Orders;
import com.sqx.app.order.enums.OrderStatus;
import com.sqx.app.shop.db.service.IShopInfoService;
import com.sqx.app.shop.domain.entity.ShopInfo;
import com.sqx.app.statistics.domain.*;
import com.sqx.app.statistics.service.StatisticsService;
import com.sqx.app.transaction.db.service.IShopWalletTransactionService;
import com.sqx.app.utils.DateUtil;
import com.sqx.app.utils.model.StartAndEndTime;
import com.sqx.app.wallet.db.service.IPayDetailsService;
import com.sqx.app.wallet.db.service.IUserMoneyService;
import com.sqx.app.wallet.domain.entity.PayDetails;
import com.sqx.app.wallet.domain.entity.UserMoney;
import com.sqx.app.withdrawal.db.service.IWithdrawalService;
import com.sqx.app.withdrawal.domain.entity.Withdrawal;
import com.sqx.common.core.exception.BizException;
import com.sqx.common.mybatis.utils.PageUtil;
import com.sqx.common.shiro.utils.UserContextHolder;
import com.sqx.domain.db.entity.UserEntity;
import com.sqx.domain.db.service.IUserService;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.*;
import java.util.stream.Collectors;

/**
 * @author chengming
 * @since 2025/9/12
 */
@Service
public class StatisticsServiceImpl implements StatisticsService {

    @Resource
    private IUserMoneyService iUserMoneyService;
    @Resource
    private IUserCouponService iUserCouponService;
    @Resource
    private IUserCardService iUserCardService;
    @Resource
    private IUserService iUserService;
    @Resource
    private IPayDetailsService iPayDetailsService;
    @Resource
    private IAppointmentService iAppointmentService;
    @Resource
    private IHairdresserService iHairdresserService;
    @Resource
    private IShopWalletTransactionService iShopWalletTransactionService;
    @Resource
    private IWithdrawalService iWithdrawalService;
    @Resource
    private IOrderService iOrderService;
    @Resource
    private IShopInfoService iShopInfoService;
    @Resource
    private IHairdresserApplyService iHairdresserApplyService;

    @Override
    public UserDataVo userData() {
        BigDecimal amount = BigDecimal.ZERO;
        UserMoney userMoney = iUserMoneyService.getOne(new LambdaQueryWrapper<UserMoney>().eq(UserMoney::getUserId, UserContextHolder.getAppUserId()));
        if (Objects.nonNull(userMoney)) {
            amount = userMoney.getMoney();
        }

        long couponCount = iUserCouponService.count(new LambdaQueryWrapper<UserCoupon>()
                .eq(UserCoupon::getUserId, UserContextHolder.getAppUserId())
                .eq(UserCoupon::getStatus, 0)
        );

        long cardCount = iUserCardService.count(new LambdaQueryWrapper<UserCard>()
                .eq(UserCard::getUserId, UserContextHolder.getAppUserId())
        );

        UserDataVo vo = new UserDataVo();
        vo.setAmount(amount);
        vo.setCouponCount(couponCount);
        vo.setCardCount(cardCount);
        return vo;
    }

    @Override
    public IndexStatisticsVo indexStatistics() {
        Long totalUserCount = getTotalUserCount();
        Long todayUserCount = getTodayUserCount();
        Long monthUserCount = getMonthUserCount();
        Long yearUserCount = getYearUserCount();

        StartAndEndTime today = DateUtil.today();
        Long todayShopCount = getShopCount(today);

        StartAndEndTime month = DateUtil.month();
        Long monthShopCount = getShopCount(month);

        StartAndEndTime year = DateUtil.year();
        Long yearShopCount = getShopCount(year);

        Long shopCount = getShopCount(null);

        IndexStatisticsVo vo = new IndexStatisticsVo();
        vo.setTotalUserCount(totalUserCount);
        vo.setTodayUserCount(todayUserCount);
        vo.setMonthUserCount(monthUserCount);
        vo.setYearUserCount(yearUserCount);
        vo.setTotalShopCount(shopCount);
        vo.setTodayShopCount(todayShopCount);
        vo.setMonthShopCount(monthShopCount);
        vo.setYearShopCount(yearShopCount);
        return vo;
    }

    private Long getShopCount(StartAndEndTime xDate) {
        if (null == xDate) {
            return iShopInfoService.count();
        }

        return iShopInfoService.count(new QueryWrapper<ShopInfo>()
                .lambda()
                .between(ShopInfo::getCreateTime, xDate.getStartTime(), xDate.getEndTime())
        );
    }

    @Override
    public UserStatisticsVo userStatistics(StatisticsBo statisticsBo) {
        statisticsBo.initFormattedDateRange();

        Long totalUserCount = getUserCount(statisticsBo.getStartTime(), statisticsBo.getEndTime());

        // 会员数
        long vipCount = iUserService.count(new LambdaQueryWrapper<UserEntity>()
                .eq(UserEntity::getIsVip, 1)
                .between(UserEntity::getCreateTime, statisticsBo.getStartTime(), statisticsBo.getEndTime())
        );

        // 普通用户数
        long normalCount = totalUserCount - vipCount;

        // 店长数
        long shopCount = iUserService.count(new LambdaQueryWrapper<UserEntity>()
                .eq(UserEntity::getIsShop, 1)
                .between(UserEntity::getCreateTime, statisticsBo.getStartTime(), statisticsBo.getEndTime())
        );

        // 理发师数
        long hairdresserCount = iUserService.count(new LambdaQueryWrapper<UserEntity>()
                .eq(UserEntity::getIsHairdresser, 1)
                .between(UserEntity::getCreateTime, statisticsBo.getStartTime(), statisticsBo.getEndTime())
        );

        UserStatisticsVo vo = new UserStatisticsVo();
        vo.setTotalCount(totalUserCount);
        vo.setVipCount(vipCount);
        vo.setNormalCount(normalCount);
        vo.setShopCount(shopCount);
        vo.setHairdresserCount(hairdresserCount);
        return vo;
    }

    @Override
    public PayStatisticsVo payStatistics(StatisticsBo statisticsBo) {
        statisticsBo.initFormattedDateRange();
        LambdaQueryWrapper<PayDetails> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper
                .eq(PayDetails::getState, 1)
                .between(PayDetails::getPayTime, statisticsBo.getStartTime(), statisticsBo.getEndTime());
        List<PayDetails> payDetailsList = iPayDetailsService.list(queryWrapper);

        Map<String, BigDecimal> map = new HashMap<>();
        for (PlatformEnum value : PlatformEnum.values()) {
            map.put(value.getCode(), BigDecimal.ZERO);
        }

        for (PayDetails payDetails : payDetailsList) {
            if (map.containsKey(payDetails.getPlatform())) {
                map.merge(payDetails.getPlatform(), payDetails.getAmount(), BigDecimal::add);
            }
        }

        List<PayStatisticsVo.DataInfo> dataInfos = new ArrayList<>();
        map.forEach((k, v) -> {
            PayStatisticsVo.DataInfo dataInfo = new PayStatisticsVo.DataInfo();
            dataInfo.setPlatform(k);
            dataInfo.setAmount(v);

            dataInfos.add(dataInfo);
        });

        PayStatisticsVo vo = new PayStatisticsVo();
        vo.setDataInfoList(dataInfos);
        return vo;
    }

    @Override
    public IPage<PayDetailsVo> payDetailPage(PayDetailsPageBo payDetailsPageBo) {
        Page<PayDetails> initPage = PageUtil.initPage(payDetailsPageBo.getPage(), payDetailsPageBo.getLimit());
        IPage<PayDetailsVo> page = iPayDetailsService.pageInfo(initPage, payDetailsPageBo);
        return page;
    }

    @Override
    public HairdresserIndexVO hairdresserIndex() {
        Long userId = UserContextHolder.getAppUserId();
        Hairdresser hairdresser = iHairdresserService.getByUserId(userId);
        if (Objects.isNull(hairdresser)) {
            throw new BizException("理发师信息不存在");
        }

        StartAndEndTime today = DateUtil.today();
        Long dayServiceNum = countHairdresser(hairdresser.getId(), today.getStartTime(), today.getEndTime());

        StartAndEndTime month = DateUtil.month();
        Long monthServiceNum = countHairdresser(hairdresser.getId(), month.getStartTime(), month.getEndTime());

        Long totalServiceNum = countHairdresser(hairdresser.getId(), null, null);

        HairdresserIndexVO vo = new HairdresserIndexVO();
        vo.setDayServiceNum(dayServiceNum);
        vo.setMonthServiceNum(monthServiceNum);
        vo.setTotalServiceNum(totalServiceNum);
        return vo;
    }

    @Override
    public HairdresserServiceVO hairdresserService(Long userId) {
        Hairdresser hairdresser = iHairdresserService.getByUserId(userId);
        if (Objects.isNull(hairdresser)) {
            throw new BizException("理发师信息不存在");
        }

        List<Appointment> appointments = iAppointmentService.list(new LambdaQueryWrapper<Appointment>()
                .eq(Appointment::getHairdresserId, hairdresser.getId())
        );

        long wait = appointments.stream()
                .filter(item -> 1 == item.getStatus())
                .count();

        long cancel = appointments.stream()
                .filter(item -> 2 == item.getStatus())
                .count();

        long complete = appointments.stream()
                .filter(item -> 4 == item.getStatus())
                .count();

        HairdresserServiceVO vo = new HairdresserServiceVO();
        vo.setWait(wait);
        vo.setCancel(cancel);
        vo.setComplete(complete);
        return vo;
    }

    @Override
    public List<HairdresserTodayVO> hairdresserToday(Long userId) {
        Hairdresser hairdresser = iHairdresserService.getByUserId(userId);
        if (Objects.isNull(hairdresser)) {
            throw new BizException("理发师信息不存在");
        }

        StartAndEndTime today = DateUtil.today();
        return iAppointmentService.listHairdresserService(hairdresser.getId(), today.getStartTime(), today.getEndTime());
    }

    @Override
    public ShopProfitVO shopProfit(Long shopId) {
        StartAndEndTime today = DateUtil.today();
        BigDecimal dayProfit = sumShopProfit(shopId, today.getStartTime(), today.getEndTime());

        StartAndEndTime month = DateUtil.month();
        BigDecimal monthProfit = sumShopProfit(shopId, month.getStartTime(), month.getEndTime());

        BigDecimal totalProfit = sumShopProfit(shopId, null, null);

        ShopProfitVO vo = new ShopProfitVO();
        vo.setDayProfit(dayProfit);
        vo.setMonthProfit(monthProfit);
        vo.setTotalProfit(totalProfit);
        return vo;
    }

    @Override
    public WithdrawStatisticsVo withdrawStatistics(StatisticsBo statisticsBo) {
        statisticsBo.initFormattedDateRange();

        LambdaQueryWrapper<Withdrawal> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper
                .between(Withdrawal::getCreateTime, statisticsBo.getStartTime(), statisticsBo.getEndTime());

        List<Withdrawal> withdrawRecordList = iWithdrawalService.list(queryWrapper);
        BigDecimal totalAmount = withdrawRecordList.stream().map(Withdrawal::getAmount).reduce(BigDecimal.ZERO, BigDecimal::add);
        Long totalCount = (long) withdrawRecordList.size();
        Long waitCount = withdrawRecordList.stream().filter(item -> Objects.equals(0, item.getState())).count();

        WithdrawStatisticsVo vo = new WithdrawStatisticsVo();
        vo.setTotalAmount(totalAmount);
        vo.setTotalCount(totalCount);
        vo.setWaitCount(waitCount);
        return vo;
    }

    @Override
    public OrderLineVO orderLine(LineStatisticsBO lineStatisticsBO) {
        List<Orders> orders = listOrder(lineStatisticsBO.getStartTime().atStartOfDay(), lineStatisticsBO.getEndTime().atTime(LocalTime.MAX));

        List<LocalDate> rangeDates = DateUtil.dateRange(lineStatisticsBO.getStartTime(), lineStatisticsBO.getEndTime());

        Map<LocalDate, Map<Integer, Long>> statMap = orders.stream()
                .collect(Collectors.groupingBy(
                        order -> order.getCreateTime().toLocalDate(),
                        Collectors.groupingBy(
                                Orders::getStatus,
                                Collectors.counting()
                        )
                ));

        OrderLineVO vo = new OrderLineVO();
        List<String> xdates = new ArrayList<>();
        List<Long> totals = new ArrayList<>();
        List<Long> unpaidCounts = new ArrayList<>();
        List<Long> paidCounts = new ArrayList<>();
        List<Long> completedCounts = new ArrayList<>();
        List<Long> cancelledCounts = new ArrayList<>();
        List<Long> refundingCounts = new ArrayList<>();
        List<Long> refundedCounts = new ArrayList<>();

        for (LocalDate date : rangeDates) {
            xdates.add(date.toString());

            Map<Integer, Long> statusCounts = statMap.getOrDefault(date, new HashMap<>());

            long unpaid = statusCounts.getOrDefault(OrderStatus.UNPAID.getCode(), 0L);
            long paid = statusCounts.getOrDefault(OrderStatus.PAID.getCode(), 0L);
            long completed = statusCounts.getOrDefault(OrderStatus.COMPLETED.getCode(), 0L);
            long cancelled = statusCounts.getOrDefault(OrderStatus.CANCELED.getCode(), 0L);
            long refunding = statusCounts.getOrDefault(OrderStatus.REFUNDING.getCode(), 0L);
            long refunded = statusCounts.getOrDefault(OrderStatus.REFUNDED.getCode(), 0L);

            // 计算总数
            long total = unpaid + paid + completed + cancelled + refunding + refunded;

            totals.add(total);
            unpaidCounts.add(unpaid);
            paidCounts.add(paid);
            completedCounts.add(completed);
            cancelledCounts.add(cancelled);
            refundingCounts.add(refunding);
            refundedCounts.add(refunded);
        }

        vo.setXDates(xdates);
        vo.setTotals(totals);
        vo.setUnpaidCount(unpaidCounts);
        vo.setPaidCounts(paidCounts);
        vo.setCompletedCounts(completedCounts);
        vo.setCancelledCounts(cancelledCounts);
        vo.setRefundingCounts(refundingCounts);
        vo.setRefundedCounts(refundedCounts);

        return vo;
    }

    @Override
    public UserLineVO userLine(LineStatisticsBO lineStatisticsBO) {
        List<LocalDate> dateRanges = DateUtil.dateRange(lineStatisticsBO.getStartTime(), lineStatisticsBO.getEndTime());

        // @liuduo优化
        List<Map<String, Object>> maps = iUserService.getBaseMapper().selectMaps(new QueryWrapper<UserEntity>()
                .select("DATE_FORMAT(create_time, '%Y-%m-%d') as dayStr", "COUNT(*) as cnt")
                .ge("create_time", lineStatisticsBO.getStartTime().atStartOfDay())
                .le("create_time", lineStatisticsBO.getEndTime().atTime(LocalTime.MAX))
                .groupBy("DATE_FORMAT(create_time, '%Y-%m-%d')")
                .orderByAsc("dayStr")
        );

        List<UserLineVO.UserLine> userLines = maps.stream().map(map -> {
            UserLineVO.UserLine dto = new UserLineVO.UserLine();
            dto.setDayStr((String) map.get("dayStr"));
            dto.setCnt((Integer) map.get("cnt"));
            return dto;
        }).collect(Collectors.toList());

        Map<String, Integer> userLineMap = userLines.stream()
                .collect(Collectors.toMap(
                        UserLineVO.UserLine::getDayStr,
                        UserLineVO.UserLine::getCnt
                ));

        List<String> xdates = new ArrayList<>();
        List<Integer> seriesData = new ArrayList<>();
        for (LocalDate date : dateRanges) {
            xdates.add(date.toString());
            seriesData.add(userLineMap.getOrDefault(date.toString(), 0));
        }

        UserLineVO vo = new UserLineVO();
        vo.setXDate(xdates);
        vo.setSeries(seriesData);
        return vo;
    }

    @Override
    public ExamineStatisticsVO examineStatistics() {
        // 待审核店铺数
        long shopNum = iShopInfoService.count(new LambdaQueryWrapper<ShopInfo>()
                .eq(ShopInfo::getStatus, 1)
        );

        // 待审核理发师数
        long hairdresserNum = iHairdresserApplyService.count(new LambdaQueryWrapper<HairdresserApply>()
                .eq(HairdresserApply::getStatus, 1)
        );

        ExamineStatisticsVO vo = new ExamineStatisticsVO();
        vo.setShopNum(shopNum);
        vo.setHairdresserNum(hairdresserNum);
        return vo;
    }

    @Override
    public CouponStatisticsVO couponStatistics(StatisticsBo statisticsBo) {
        statisticsBo.initFormattedDateRange();

        // 已领取优惠券
        long totalCount = iUserCouponService.count(new LambdaQueryWrapper<UserCoupon>()
                .between(UserCoupon::getCreateTime, statisticsBo.getStartTime(), statisticsBo.getEndTime())
        );

        // 已使用优惠券
        long usedCount = iUserCouponService.count(new LambdaQueryWrapper<UserCoupon>()
                .eq(UserCoupon::getStatus, 1)
                .between(UserCoupon::getCreateTime, statisticsBo.getStartTime(), statisticsBo.getEndTime())
        );

        // 失效优惠券
        long expireCount = iUserCouponService.count(new LambdaQueryWrapper<UserCoupon>()
                .eq(UserCoupon::getStatus, 2)
                .between(UserCoupon::getCreateTime, statisticsBo.getStartTime(), statisticsBo.getEndTime())
        );

        BigDecimal totalAmount = iUserCouponService.sumAmount(null, statisticsBo.getStartTime(), statisticsBo.getEndTime());
        BigDecimal usedAmount = iUserCouponService.sumAmount(1, statisticsBo.getStartTime(), statisticsBo.getEndTime());
        BigDecimal expireAmount = iUserCouponService.sumAmount(2, statisticsBo.getStartTime(), statisticsBo.getEndTime());

        CouponStatisticsVO vo = new CouponStatisticsVO();
        vo.setTotalCount(totalCount);
        vo.setUsedCount(usedCount);
        vo.setExpireCount(expireCount);
        vo.setTotalAmount(totalAmount);
        vo.setUsedAmount(usedAmount);
        vo.setExpireAmount(expireAmount);

        return vo;
    }

    @Override
    public OrderStatisticsVO orderStatistics(StatisticsBo statisticsBo) {
        statisticsBo.initFormattedDateRange();

        OrderStatus[] orderStatuses = OrderStatus.values();

        List<OrderStatisticsVO.DataInfo> dataInfos = new ArrayList<>();
        for (OrderStatus orderStatus : orderStatuses) {
            OrderStatisticsVO.DataInfo dataInfo = new OrderStatisticsVO.DataInfo();
            Long count = countOrder(orderStatus.getCode(), statisticsBo.getStartTime(), statisticsBo.getEndTime());

            dataInfo.setStatus(orderStatus.getCode());
            dataInfo.setDesc(orderStatus.getDesc());
            dataInfo.setCount(count);
            dataInfos.add(dataInfo);
        }

        OrderStatisticsVO vo = new OrderStatisticsVO();
        vo.setDataInfos(dataInfos);
        return vo;
    }

    private Long countOrder(Integer status, LocalDateTime startTime, LocalDateTime endTime) {
        return iOrderService.count(new LambdaQueryWrapper<Orders>()
                .eq(Orders::getStatus, status)
                .between(Orders::getCreateTime, startTime, endTime)
        );
    }

    private List<Orders> listOrder(LocalDateTime startTime, LocalDateTime endTime) {
        return iOrderService.list(new LambdaQueryWrapper<Orders>()
                .between(Orders::getCreateTime, startTime, endTime)
        );
    }

    private BigDecimal sumShopProfit(Long shopId, LocalDateTime startTime, LocalDateTime endTime) {
        return iShopWalletTransactionService.sumShopProfit(shopId, startTime, endTime);
    }

    private Long countHairdresser(Long hairdresserId, LocalDateTime startTime, LocalDateTime endTime) {
        LambdaQueryWrapper<Appointment> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper
                .eq(Appointment::getHairdresserId, hairdresserId)
                .eq(Appointment::getStatus, 4)
                .between(Objects.nonNull(startTime) && Objects.nonNull(endTime), Appointment::getVerifyTime, startTime, endTime);

        return iAppointmentService.count(queryWrapper);
    }

    private Long getUserCount(LocalDateTime startTime, LocalDateTime endTime) {
        LambdaQueryWrapper<UserEntity> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.between(UserEntity::getCreateTime, startTime, endTime);

        return iUserService.count(queryWrapper);
    }

    private Long getYearUserCount() {
        StartAndEndTime startAndEndTime = DateUtil.year();

        LambdaQueryWrapper<UserEntity> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.between(UserEntity::getCreateTime, startAndEndTime.getStartTime(), startAndEndTime.getEndTime());

        return iUserService.count(queryWrapper);
    }

    private Long getMonthUserCount() {
        StartAndEndTime startAndEndTime = DateUtil.month();

        LambdaQueryWrapper<UserEntity> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.between(UserEntity::getCreateTime, startAndEndTime.getStartTime(), startAndEndTime.getEndTime());

        return iUserService.count(queryWrapper);
    }

    private Long getTodayUserCount() {
        StartAndEndTime startAndEndTime = DateUtil.today();

        LambdaQueryWrapper<UserEntity> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.between(UserEntity::getCreateTime, startAndEndTime.getStartTime(), startAndEndTime.getEndTime());

        return iUserService.count(queryWrapper);
    }

    private Long getTotalUserCount() {
        return iUserService.count();
    }
}
