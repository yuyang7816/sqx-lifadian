package com.sqx.app.order.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.app.appointment.db.service.IAppointmentService;
import com.sqx.app.appointment.domain.entity.Appointment;
import com.sqx.app.base.pay.enums.PlatformEnum;
import com.sqx.app.base.pay.service.AlipayService;
import com.sqx.app.base.pay.service.WxPayService;
import com.sqx.app.card.userCard.db.service.IUserCardService;
import com.sqx.app.card.userCard.domain.entity.UserCard;
import com.sqx.app.coupon.userCoupon.db.service.IUserCouponService;
import com.sqx.app.coupon.userCoupon.domain.entity.UserCoupon;
import com.sqx.app.evaluate.db.service.IEvaluateService;
import com.sqx.app.evaluate.domain.entity.Evaluate;
import com.sqx.app.order.db.mapper.OrderMapper;
import com.sqx.app.order.domain.bo.*;
import com.sqx.app.order.domain.entity.Orders;
import com.sqx.app.order.domain.vo.OrdersVo;
import com.sqx.app.order.db.service.IOrderService;
import com.sqx.app.order.domain.vo.ShopOrderCountVO;
import com.sqx.app.order.enums.OrderStatus;
import com.sqx.app.order.service.OrderService;
import com.sqx.app.shop.db.service.IShopInfoService;
import com.sqx.app.timePeriod.db.mapper.TimePeriodMapper;
import com.sqx.app.timePeriod.domain.entity.TimePeriod;
import com.sqx.app.transaction.db.service.IShopWalletTransactionService;
import com.sqx.app.wallet.db.service.IPayDetailsService;
import com.sqx.app.wallet.db.service.IUserMoneyDetailsService;
import com.sqx.app.wallet.db.service.IUserMoneyService;
import com.sqx.app.wallet.domain.entity.PayDetails;
import com.sqx.common.core.exception.BizException;
import com.sqx.common.mybatis.utils.PageUtil;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 订单 服务实现类
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-07-07 10:09:56
 */
@Service
public class OrderServiceImpl implements OrderService {

    @Resource
    private IOrderService iOrderService;
    @Resource
    private OrderMapper orderMapper;
    @Resource
    private IUserMoneyDetailsService iUserMoneyDetailsService;
    @Resource
    private IUserMoneyService iUserMoneyService;
    @Resource
    private IAppointmentService iAppointmentService;
    @Resource
    private AlipayService alipayService;
    @Resource
    private WxPayService wxPayService;
    @Resource
    private IPayDetailsService iPayDetailsService;
    @Resource
    private IShopWalletTransactionService iShopWalletTransactionService;
    @Resource
    private IShopInfoService iShopInfoService;
    @Resource
    private IEvaluateService iEvaluateService;
    @Resource
    private IUserCouponService iUserCouponService;
    @Resource
    private IUserCardService iUserCardService;

    @Resource
    private TimePeriodMapper timePeriodMapper;

    @Override
    public Orders saveInfo(OrderSaveBo orderSaveBo) {
        Orders orders = new Orders();
        BeanUtils.copyProperties(orderSaveBo, orders);
        orders.setStatus(OrderStatus.UNPAID.getCode());

        iOrderService.save(orders);
        return orders;
    }

    @Override
    public IPage<OrdersVo> pageInfo(OrderPageBo orderPageBo) {
        Page<Orders> initPage = PageUtil.initPage(orderPageBo.getPage(), orderPageBo.getLimit());

        IPage<OrdersVo> voIPage = orderMapper.page(initPage, orderPageBo);
        return voIPage;
    }

    @Override
    public OrdersVo info(OrderInfoBo orderInfoBo) {
        OrdersVo vo = orderMapper.info(orderInfoBo.getId());
        if (Objects.isNull(vo)) {
            throw new BizException("信息不存在");
        }

        boolean isComment = iEvaluateService.exists(new LambdaQueryWrapper<Evaluate>()
                .eq(Evaluate::getOrderId, orderInfoBo.getId())
                .eq(Evaluate::getUserId, orderInfoBo.getUserId())
        );
        vo.setIsComment(isComment);
        return vo;
    }

    @Override
    public void updateInfo(OrderUpdateBo orderUpdateBo) {
        Appointment appointment = iAppointmentService.getOne(new LambdaQueryWrapper<Appointment>()
                .eq(Appointment::getId, orderUpdateBo.getAppointmentId()));
        if (Objects.isNull(appointment)) {
            throw new BizException("预约信息不存在");
        }
        TimePeriod timePeriod = timePeriodMapper.selectOne(new LambdaQueryWrapper<TimePeriod>()
                .eq(TimePeriod::getId, orderUpdateBo.getTimePeriodId())
        );
        if (Objects.isNull(timePeriod)) {
            throw new BizException("预约时间段不存在");
        }
        iAppointmentService.update(null,new LambdaUpdateWrapper<Appointment>()
                .eq(Appointment::getId, appointment.getId())
                .set(Appointment::getAppointmentDate,orderUpdateBo.getAppointmentDate())
                .set(Appointment::getTimePeriodId,orderUpdateBo.getTimePeriodId()));
        Orders orders = new Orders();
        BeanUtils.copyProperties(orderUpdateBo, orders);

        iOrderService.updateById(orders);
    }

    @Override
    public void delete(OrderInfoBo orderInfoBo) {
        iOrderService.removeById(orderInfoBo.getId());
    }

    @Override
    public void verify(OrderInfoBo orderInfoBo) {
        Orders orders = null;
        if (Objects.nonNull(orderInfoBo.getId())) {
            orders = iOrderService.getById(orderInfoBo.getId());
            if (Objects.isNull(orders)) {
                throw new BizException("订单信息不存在");
            }
        }

        if (StringUtils.isNotBlank(orderInfoBo.getOrderNo())) {
            orders = iOrderService.getByOrderNo(orderInfoBo.getOrderNo());
            if (Objects.isNull(orders)) {
                throw new BizException("订单信息不存在");
            }
        }

        UpdateWrapper<Orders> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda()
                .eq(Objects.nonNull(orderInfoBo.getId()), Orders::getId, orderInfoBo.getId())
                .eq(StringUtils.isNotBlank(orderInfoBo.getOrderNo()), Orders::getOrderNo, orderInfoBo.getOrderNo())
                .set(Orders::getStatus, OrderStatus.COMPLETED.getCode())
                .set(Orders::getVerifyTime, LocalDateTime.now());
        iOrderService.update(new Orders(), updateWrapper);

        Appointment appointment = iAppointmentService.getOne(new LambdaQueryWrapper<Appointment>()
                .eq(Appointment::getId, orders.getAppointmentId())
        );
        iAppointmentService.update(new LambdaUpdateWrapper<Appointment>()
                .eq(Appointment::getId, orders.getAppointmentId())
                .set(Appointment::getStatus, 4)
                .set(Appointment::getVerifyTime, LocalDateTime.now())
        );

        iShopInfoService.incrAmount(appointment.getShopId(), orders.getAmount());
        iShopWalletTransactionService.saveShopProfit(appointment.getShopId(), orders.getAmount());
    }

    @Override
    public void cancel(Long orderId) {
        QueryWrapper<Orders> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(Orders::getId, orderId);
        Orders orders = iOrderService.getOne(queryWrapper);
        if (Objects.isNull(orders)) {
            throw new BizException("订单信息不存在");
        }

        if (!Objects.equals(orders.getStatus(), OrderStatus.UNPAID.getCode())) {
            throw new BizException("不能取消该订单");
        }

        UpdateWrapper<Orders> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda()
                .eq(Orders::getId, orderId)
                .set(Orders::getStatus, OrderStatus.CANCELED.getCode());
        iOrderService.update(orders, updateWrapper);

        // 优惠券
        if (Objects.nonNull(orders.getCouponId())) {
            UserCoupon userCoupon = iUserCouponService.getById(orders.getCouponId());
            if (Objects.isNull(userCoupon)) {
                throw new BizException("优惠券不存在");
            }

            iUserCouponService.update(new LambdaUpdateWrapper<UserCoupon>()
                    .eq(UserCoupon::getId, orders.getCouponId())
                    .set(UserCoupon::getStatus, 0)
            );
        }

        // u礼卡
        if (Objects.nonNull(orders.getCardId())) {
            UserCard userCard = iUserCardService.getById(orders.getCardId());
            if (Objects.isNull(userCard)) {
                throw new BizException("u礼卡信息不存在");
            }

            iUserCardService.incrBalance(orders.getCardId(), orders.getCardAmount());
        }
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void refund(OrderRefundBo orderRefundBo) {
        /*
         * 请求平台退款（余额）
         * 修改订单状态
         *
         * 如果是余额支付，添加用户钱包详情
         */
        Orders orders = iOrderService.getById(orderRefundBo.getOrderId());
        if (Objects.isNull(orders)) {
            throw new BizException("订单信息不存在");
        }

        PayDetails payDetails = iPayDetailsService.getOne(new LambdaQueryWrapper<PayDetails>().eq(PayDetails::getOrderNo, orders.getOrderNo()));

        BigDecimal amount = Objects.isNull(orderRefundBo.getAmount()) ? orders.getAmount() : orderRefundBo.getAmount();
        platformRefund(orders.getOrderNo(), payDetails.getTradeNo(), orders.getPlatform(), amount);

        iOrderService.update(new LambdaUpdateWrapper<Orders>()
                .eq(Orders::getId, orders.getId())
                .set(Orders::getStatus, OrderStatus.REFUNDED.getCode())
        );

        if (Objects.equals(PlatformEnum.BALANCE.getCode(), orders.getPlatform())) {
            iUserMoneyService.incr(orders.getUserId(), amount);
            iUserMoneyDetailsService.saveRefund(orders.getUserId(), orders.getOrderNo(), amount);
        }

        // 取消预约
        iAppointmentService.update(new Appointment(), new LambdaUpdateWrapper<Appointment>()
                .eq(Appointment::getId, orders.getAppointmentId())
                .set(Appointment::getStatus, 2)
        );

        // 优惠券
        if (Objects.nonNull(orders.getCouponId())) {
            UserCoupon userCoupon = iUserCouponService.getById(orders.getCouponId());
            if (Objects.isNull(userCoupon)) {
                throw new BizException("优惠券不存在");
            }

            iUserCouponService.update(new LambdaUpdateWrapper<UserCoupon>()
                    .eq(UserCoupon::getId, orders.getCouponId())
                    .set(UserCoupon::getStatus, 0)
            );
        }

        // u礼卡
        if (Objects.nonNull(orders.getCardId())) {
            UserCard userCard = iUserCardService.getById(orders.getCardId());
            if (Objects.isNull(userCard)) {
                throw new BizException("u礼卡信息不存在");
            }

            iUserCardService.incrBalance(orders.getCardId(), orders.getCardAmount());
        }
    }

    @Override
    public List<ShopOrderCountVO> shopOrderCount(Long shopId) {
        List<ShopOrderCountVO> voList = iOrderService.shopOrderCount(shopId);

        Map<Integer, Integer> countMap = voList.stream()
                .collect(Collectors.toMap(ShopOrderCountVO::getStatus, ShopOrderCountVO::getCount));

        return Arrays.stream(OrderStatus.values())
                .map(status -> {
                    ShopOrderCountVO vo = new ShopOrderCountVO();
                    vo.setStatus(status.getCode());
                    vo.setCount(countMap.getOrDefault(status.getCode(), 0));
                    return vo;
                })
                .collect(Collectors.toList());
    }

    /**
     * 请求平台退款
     * @param platform 平台
     * @param amount 退款金额
     */
    private void platformRefund(String orderNo, String tradeNo, String platform, BigDecimal amount) {
        if (Objects.equals(PlatformEnum.WX.getCode(), platform)) {
            wxPayService.refund(orderNo, tradeNo, amount);
        }

        if (Objects.equals(PlatformEnum.ALI.getCode(), platform)) {
            alipayService.refund(orderNo, tradeNo, amount);
        }
    }
}
