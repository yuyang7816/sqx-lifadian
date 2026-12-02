package com.sqx.app.base.pay.business.service.impl;

import com.alibaba.fastjson2.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.sqx.app.appointment.db.service.IAppointmentService;
import com.sqx.app.appointment.domain.entity.Appointment;
import com.sqx.app.base.pay.business.service.CallbackService;
import com.sqx.app.card.card.db.service.ICardService;
import com.sqx.app.card.card.domain.entity.Card;
import com.sqx.app.card.cardValue.db.service.ICardValueService;
import com.sqx.app.card.cardValue.domain.entity.CardValue;
import com.sqx.app.card.userCard.db.service.IUserCardService;
import com.sqx.app.card.userCard.domain.entity.UserCard;
import com.sqx.app.order.db.service.IOrderService;
import com.sqx.app.order.domain.entity.Orders;
import com.sqx.app.order.enums.OrderStatus;
import com.sqx.app.vip.info.db.service.IVipInfoService;
import com.sqx.app.vip.info.domain.entity.VipInfo;
import com.sqx.app.vip.info.enums.VipType;
import com.sqx.app.vip.user.db.service.IUserVipService;
import com.sqx.app.vip.user.domain.entity.UserVip;
import com.sqx.app.wallet.db.service.IPayDetailsService;
import com.sqx.app.wallet.db.service.IUserMoneyDetailsService;
import com.sqx.app.wallet.db.service.IUserMoneyService;
import com.sqx.app.wallet.domain.entity.PayDetails;
import com.sqx.common.core.exception.BizException;
import com.sqx.domain.db.entity.UserEntity;
import com.sqx.domain.db.service.IUserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * @author chengming
 * @since 2025/4/21
 *
 * 回调业务
 */
@Slf4j
@Service
public class CallbackServiceImpl implements CallbackService {

    @Resource
    private IPayDetailsService iPayDetailsService;
    @Resource
    private IAppointmentService iAppointmentService;
    @Resource
    private IOrderService iOrderService;
    @Resource
    private IUserVipService iUserVipService;
    @Resource
    private IVipInfoService iVipInfoService;
    @Resource
    private ICardService iCardService;
    @Resource
    private ICardValueService iCardValueService;
    @Resource
    private IUserCardService iUserCardService;
    @Resource
    private IUserService iUserService;
    @Resource
    private IUserMoneyService iUserMoneyService;
    @Resource
    private IUserMoneyDetailsService iUserMoneyDetailsService;

    @Override
    public void successProcess(String orderNo, String tradeNo) {
        log.info("回调业务处理");

        PayDetails payDetails = getPayDetailsByOrderNo(orderNo);
        if (!Objects.equals(payDetails.getState(), 0)) {
            log.error("支付订单状态异常, {}", payDetails.getState());
            throw new BizException("支付订单状态异常");
        }

        if (Objects.equals(payDetails.getBusinessType(), 1)) {
            appointment(payDetails);
        } else if (Objects.equals(payDetails.getBusinessType(), 2)) {
            vip(payDetails);
        } else if (Objects.equals(payDetails.getBusinessType(), 3)) {
            card(payDetails);
        } else if (Objects.equals(payDetails.getBusinessType(), 4)) {
            recharge(payDetails);
        } else {
            throw new BizException("不支持的业务" + payDetails.getBusinessType());
        }

        updatePayDetails(payDetails, tradeNo);
    }

    // 充值余额
    private void recharge(PayDetails payDetails) {
        iUserMoneyService.incr(payDetails.getUserId(), payDetails.getAmount());

        iUserMoneyDetailsService.saveRecharge(payDetails.getUserId(), payDetails.getAmount());
    }

    @Override
    public void refundProcess(String orderNo, String refundId) {
        Orders orders = iOrderService.getOne(new LambdaQueryWrapper<Orders>().eq(Orders::getOrderNo, orderNo));
        if (Objects.isNull(orders)) {
            throw new BizException("退款订单信息不存在");
        }

        if (!Objects.equals(OrderStatus.REFUNDING.getCode(), orders.getStatus())) {
            throw new BizException("订单状态不在退款中，不能退款");
        }

        // 修改订单状态
        iOrderService.update(new Orders(), new LambdaUpdateWrapper<Orders>()
                .eq(Orders::getOrderNo, orderNo)
                .set(Orders::getStatus, OrderStatus.REFUNDED.getCode())
        );

        // 修改支付详情
        iPayDetailsService.update(new PayDetails(), new LambdaUpdateWrapper<PayDetails>()
                .eq(PayDetails::getOrderNo, orderNo)
                .eq(PayDetails::getBusinessType, 9)
                .set(PayDetails::getTradeNo, refundId)
                .set(PayDetails::getPayTime, LocalDateTime.now())
                .set(PayDetails::getState, 1)
        );
    }

    /**
     * u礼卡回调业务
     */
    private void card(PayDetails payDetails) {
        String extend = payDetails.getExtend();
        JSONObject extendJson = JSONObject.parse(extend);

        // u礼卡信息
        Long cardId = extendJson.getLong("cardId");
        Long cardValueId = extendJson.getLong("cardValueId");
        Long num = extendJson.getLong("num");

        Card card = iCardService.getById(cardId);
        if (Objects.isNull(card)) {
            throw new BizException("u礼卡信息不存在");
        }

        CardValue cardValue = iCardValueService.getById(cardValueId);
        if (Objects.isNull(cardValue)) {
            throw new BizException("u礼卡规格信息不存在");
        }

        List<UserCard> userCardList = new ArrayList<>(Math.toIntExact(num));
        for (long i = 0L; i < num; i++) {
            UserCard userCard = new UserCard();
            userCard.setUserId(payDetails.getUserId());
            userCard.setName(card.getName());
            userCard.setImg(card.getImg());
            userCard.setFaceValue(cardValue.getFaceValue());
            userCard.setPrice(cardValue.getPrice());
            userCard.setBalance(cardValue.getFaceValue());
            userCard.setStatus(1);

            userCardList.add(userCard);
        }

        iUserCardService.saveBatch(userCardList);
    }

    /**
     * 会员回调业务
     */
    private void vip(PayDetails payDetails) {
        String extend = payDetails.getExtend();
        JSONObject extendJson = JSONObject.parse(extend);
        // 查询会员信息
        Long vipInfoId = extendJson.getLong("vipInfoId");
        VipInfo vipInfo = iVipInfoService.getById(vipInfoId);
        if (Objects.isNull(vipInfo)) {
            throw new BizException("会员信息不存在");
        }

        // 保存用户vip
        UserVip userVip = iUserVipService.getOne(new LambdaQueryWrapper<UserVip>()
                .eq(UserVip::getUserId, payDetails.getUserId())
        );

        if (Objects.isNull(userVip)) {
            // 新增
            UserVip userVipInfo = new UserVip();
            userVipInfo.setUserId(payDetails.getUserId());
            userVipInfo.setVipInfoId(vipInfo.getId());
            userVipInfo.setVipType(vipInfo.getType());
            userVipInfo.setStatus(1);

            // 计算过期时间
            LocalDateTime expireTime = computeVipExpireTime(LocalDateTime.now(), vipInfo.getType());
            userVipInfo.setExpireTime(expireTime);
            iUserVipService.save(userVipInfo);

            iUserService.update(new LambdaUpdateWrapper<UserEntity>()
                    .eq(UserEntity::getUserId, payDetails.getUserId())
                    .set(UserEntity::getIsVip, 1)
            );

            return;
        }

        if (Objects.equals(userVip.getStatus(), 1)) {
            // 续费
            LocalDateTime expireTime = computeVipExpireTime(userVip.getExpireTime(), vipInfo.getType());

            UpdateWrapper<UserVip> updateWrapper = new UpdateWrapper<>();
            updateWrapper.lambda()
                    .eq(UserVip::getId, userVip.getId())
                    .eq(UserVip::getUserId, userVip.getUserId())
                    .set(UserVip::getExpireTime, expireTime);
            iUserVipService.update(new UserVip(), updateWrapper);
            return;
        }

        // 到期重开
        LocalDateTime expireTime = computeVipExpireTime(LocalDateTime.now(), vipInfo.getType());

        UpdateWrapper<UserVip> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda()
                .eq(UserVip::getId, userVip.getId())
                .eq(UserVip::getUserId, userVip.getUserId())
                .set(UserVip::getStatus, 1)
                .set(UserVip::getExpireTime, expireTime);
        iUserVipService.update(new UserVip(), updateWrapper);

        iUserService.update(new LambdaUpdateWrapper<UserEntity>()
                .eq(UserEntity::getUserId, payDetails.getUserId())
                .set(UserEntity::getIsVip, 1)
        );
    }

    /**
     * 计算vip过期时间
     * @param startTime 开始时间
     * @param type 会员类型
     * @return 过期时间
     */
    private LocalDateTime computeVipExpireTime(LocalDateTime startTime, Integer type) {
        Integer vipDay = VipType.getVipDay(type);
        return startTime.plusDays(vipDay);
    }

    private void updatePayDetails(PayDetails payDetails, String tradeNo) {
        // 更新支付详情
        UpdateWrapper<PayDetails> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda()
                .eq(PayDetails::getOrderNo, payDetails.getOrderNo())
                .set(PayDetails::getTradeNo, tradeNo)
                .set(PayDetails::getState, 1)
                .set(PayDetails::getPayTime, LocalDateTime.now());

        iPayDetailsService.update(new PayDetails(), updateWrapper);
    }

    /**
     * 预约业务
     */
    private void appointment(PayDetails payDetails) {
        // 查询订单信息
        Orders orders = iOrderService.getOne(new LambdaQueryWrapper<Orders>().eq(Orders::getOrderNo, payDetails.getOrderNo()));
        if (Objects.isNull(orders)) {
            log.error("订单信息不存在: {}", payDetails.getOrderNo());
            return;
        }

        // 修改订单状态
        UpdateWrapper<Orders> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda()
                .eq(Orders::getOrderNo, payDetails.getOrderNo())
                .set(Orders::getStatus, OrderStatus.PAID.getCode());
        iOrderService.update(new Orders(), updateWrapper);

        // 修改预约信息
        iAppointmentService.update(new Appointment(), new LambdaUpdateWrapper<Appointment>()
                .eq(Appointment::getId, orders.getAppointmentId())
                .set(Appointment::getStatus, 1));
    }

    private PayDetails getPayDetailsByOrderNo(String orderNo) {
        QueryWrapper<PayDetails> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(PayDetails::getOrderNo, orderNo);

        PayDetails payDetails = iPayDetailsService.getOne(queryWrapper);
        if (Objects.isNull(payDetails)) {
            throw new BizException("订单信息不存在");
        }

        return payDetails;
    }
}
