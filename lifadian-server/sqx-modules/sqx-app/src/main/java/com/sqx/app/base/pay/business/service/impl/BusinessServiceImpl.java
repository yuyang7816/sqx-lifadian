package com.sqx.app.base.pay.business.service.impl;

import com.alibaba.fastjson2.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.paypal.orders.Order;
import com.sqx.app.appointment.db.service.IAppointmentService;
import com.sqx.app.appointment.domain.entity.Appointment;
import com.sqx.app.base.pay.business.service.BusinessService;
import com.sqx.app.base.pay.domain.BusinessParam;
import com.sqx.app.base.pay.enums.BusinessType;
import com.sqx.app.card.userCard.db.service.IUserCardService;
import com.sqx.app.card.userCard.domain.entity.UserCard;
import com.sqx.app.coupon.userCoupon.db.service.IUserCouponService;
import com.sqx.app.coupon.userCoupon.domain.entity.UserCoupon;
import com.sqx.app.coupon.userCoupon.domain.vo.UserCouponVo;
import com.sqx.app.order.db.service.IOrderService;
import com.sqx.app.order.domain.entity.Orders;
import com.sqx.app.order.enums.OrderStatus;
import com.sqx.app.order.enums.OrderType;
import com.sqx.app.timePeriod.db.service.ITimePeriodService;
import com.sqx.app.timePeriod.domain.entity.TimePeriod;
import com.sqx.app.wallet.db.service.IPayDetailsService;
import com.sqx.app.wallet.domain.entity.PayDetails;
import com.sqx.common.core.exception.BizException;
import com.sqx.common.core.utils.GenUtil;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Objects;

/**
 * @author chengming
 * @since 2025/4/21
 */
@Slf4j
@Service
public class BusinessServiceImpl implements BusinessService {

    @Resource
    private IPayDetailsService iPayDetailsService;
    @Resource
    private IAppointmentService iAppointmentService;
    @Resource
    private IOrderService iOrderService;
    @Resource
    private IUserCardService iUserCardService;
    @Resource
    private IUserCouponService iUserCouponService;
    @Resource
    private ITimePeriodService iTimePeriodService;

    @Override
    public void process(BusinessParam param) {
        log.info("支付业务处理");

        if (Objects.equals(param.getBusinessType(), 1)) {
            appointment(param);
        } else if (Objects.equals(param.getBusinessType(), 2)) {
            vip(param);
        } else if (Objects.equals(param.getBusinessType(), 3)) {
            card(param);
        } else if (Objects.equals(param.getBusinessType(), 4)) {
            recharge(param);
        } else {
            throw new BizException("不支持的业务");
        }
    }

    // 充值余额
    private void recharge(BusinessParam param) {
        String orderNo;
        if (StringUtils.isBlank(param.getOrderNo())) {
            orderNo = GenUtil.genOrderNo();
        } else {
            orderNo = param.getOrderNo();
        }

        PayDetails payDetails = new PayDetails();
        payDetails.setUserId(param.getUserId());
        payDetails.setPlatform(param.getPlatform());
        payDetails.setTradeType(param.getTradeType());
        payDetails.setOrderNo(orderNo);
        payDetails.setAmount(param.getAmount());
        payDetails.setBusinessType(param.getBusinessType());
        payDetails.setState(0);
        payDetails.setExtend(JSONObject.toJSONString(param.getExtensions()));
        iPayDetailsService.save(payDetails);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void refund(String orderNo, String tradeNo, BigDecimal amount) {
        Orders orders = iOrderService.getOne(new LambdaQueryWrapper<Orders>().eq(Orders::getOrderNo, orderNo));
        if (Objects.isNull(orders)) {
            throw new BizException("退款订单不存在");
        }

        iOrderService.update(new Orders(), new LambdaUpdateWrapper<Orders>()
                .eq(Orders::getOrderNo, orderNo)
                .set(Orders::getStatus, OrderStatus.REFUNDING.getCode())
        );

        PayDetails payDetails = new PayDetails();
        payDetails.setUserId(orders.getUserId());
        payDetails.setOrderNo(orderNo);
        payDetails.setAmount(amount);
        payDetails.setPlatform(orders.getPlatform());
        payDetails.setBusinessType(9);
        payDetails.setState(0);
        payDetails.setRemark("退款");


        iPayDetailsService.save(payDetails);
    }

    /**
     * 购买u礼卡业务
     */
    private void card(BusinessParam param) {
        String orderNo;
        if (StringUtils.isBlank(param.getOrderNo())) {
            orderNo = GenUtil.genOrderNo();
        } else {
            orderNo = param.getOrderNo();
        }

        PayDetails payDetails = new PayDetails();
        payDetails.setUserId(param.getUserId());
        payDetails.setPlatform(param.getPlatform());
        payDetails.setTradeType(param.getTradeType());
        payDetails.setOrderNo(orderNo);
        payDetails.setAmount(param.getAmount());
        payDetails.setBusinessType(param.getBusinessType());
        payDetails.setState(0);
        payDetails.setExtend(JSONObject.toJSONString(param.getExtensions()));
        iPayDetailsService.save(payDetails);
    }

    /**
     * 购买vip业务
     */
    private void vip(BusinessParam param) {
        String orderNo;
        if (StringUtils.isBlank(param.getOrderNo())) {
            orderNo = GenUtil.genOrderNo();
        } else {
            orderNo = param.getOrderNo();
        }

        PayDetails payDetails = new PayDetails();
        payDetails.setUserId(param.getUserId());
        payDetails.setPlatform(param.getPlatform());
        payDetails.setTradeType(param.getTradeType());
        payDetails.setOrderNo(orderNo);
        payDetails.setAmount(param.getAmount());
        payDetails.setBusinessType(param.getBusinessType());
        payDetails.setState(0);
        payDetails.setExtend(JSONObject.toJSONString(param.getExtensions()));
        iPayDetailsService.save(payDetails);
    }

    /**
     * 预约业务
     * @param param 支付参数
     */
    @Transactional(rollbackFor = Exception.class)
    public void appointment(BusinessParam param) {
        String extensionsJson = JSONObject.toJSONString(param.getExtensions());
        JSONObject extensions = JSONObject.parse(extensionsJson);

        Long shopId = extensions.getLong("shopId");
        Long hairdresserId = extensions.getLong("hairdresserId");
        Long itemId = extensions.getLong("itemId");
        Long timePeriodId = extensions.getLong("timePeriodId");
        LocalDate appointmentDate = extensions.getObject("appointmentDate", LocalDate.class);
        Long userCouponId = extensions.getLong("userCouponId");
        Long userCardId = extensions.getLong("userCardId");
        BigDecimal userCardAmount = extensions.getBigDecimal("userCardAmount");
        BigDecimal payableAmount = extensions.getBigDecimal("payableAmount");
        String appointmentName = extensions.getString("appointmentName");
        String appointmentPhone = extensions.getString("appointmentPhone");
        Long appointmentId = extensions.getLong("appointmentId");

        TimePeriod timePeriod = iTimePeriodService.getById(timePeriodId);
        if (Objects.isNull(timePeriod)) {
            throw new BizException("预约时间段不存在");
        }

        // 优惠券
        BigDecimal couponAmount = BigDecimal.ZERO;
        if (Objects.nonNull(userCouponId)) {
            UserCoupon userCoupon = iUserCouponService.getById(userCouponId);
            if (Objects.isNull(userCoupon)) {
                throw new BizException("优惠券不存在");
            }

            couponAmount = userCoupon.getAmount();
            iUserCouponService.update(new LambdaUpdateWrapper<UserCoupon>()
                    .eq(UserCoupon::getId, userCouponId)
                    .set(UserCoupon::getStatus, 1)
            );
        }

        Appointment appointmentExist = iAppointmentService.getById(appointmentId);
        if (Objects.isNull(appointmentExist)) {
            Appointment appointment = new Appointment();
            appointment.setUserId(param.getUserId());
            appointment.setShopId(shopId);
            appointment.setHairdresserId(hairdresserId);
            appointment.setItemId(itemId);
            appointment.setTimePeriodId(timePeriodId);
            appointment.setAppointmentDate(appointmentDate);
            appointment.setStatus(3);
            iAppointmentService.save(appointment);

            appointmentId = appointment.getId();
        }

        Orders orderExist = iOrderService.getByOrderNo(param.getOrderNo());
        if (Objects.isNull(orderExist)) {
            // 保存订单信息
            Orders orders = new Orders();
            orders.setUserId(param.getUserId());
            orders.setAppointmentId(appointmentId);

            orders.setOrderNo(param.getOrderNo());
            orders.setCouponId(userCouponId);
            orders.setAmount(param.getAmount());
            orders.setPayableAmount(param.getPayableAmount());
            orders.setType(OrderType.APPOINTMENT.getCode());
            orders.setStatus(OrderStatus.UNPAID.getCode());
            orders.setCardId(userCardId);
            orders.setCardAmount(Objects.nonNull(userCardId) ? userCardAmount : BigDecimal.ZERO);
            orders.setCouponAmount(couponAmount);
            orders.setPlatform(param.getPlatform());
            orders.setPayableAmount(payableAmount);
            orders.setAppointmentName(appointmentName);
            orders.setAppointmentPhone(appointmentPhone);
            iOrderService.save(orders);
        }

        PayDetails payDetailsExist = iPayDetailsService.getOne(new LambdaQueryWrapper<PayDetails>()
                .eq(PayDetails::getOrderNo, param.getOrderNo())
        );
        if (Objects.isNull(payDetailsExist)) {
            // 保存支付详情信息
            PayDetails payDetails = new PayDetails();
            payDetails.setUserId(param.getUserId());
            payDetails.setPlatform(param.getPlatform());
            payDetails.setTradeType(param.getTradeType());
            payDetails.setOrderNo(param.getOrderNo());
            payDetails.setAmount(param.getAmount());
            payDetails.setBusinessType(param.getBusinessType());
            payDetails.setState(0);
            payDetails.setExtend(JSONObject.toJSONString(param.getExtensions()));
            iPayDetailsService.save(payDetails);
        }

        // u礼卡
        if (Objects.nonNull(userCardId)) {
            UserCard userCard = iUserCardService.getById(userCardId);
            if (Objects.isNull(userCard)) {
                throw new BizException("u礼卡信息不存在");
            }

            if (userCard.getBalance().compareTo(userCardAmount) < 0) {
                throw new BizException("u礼卡余额不足");
            }

            iUserCardService.decrBalance(userCardId, userCardAmount);
        }
    }
}
