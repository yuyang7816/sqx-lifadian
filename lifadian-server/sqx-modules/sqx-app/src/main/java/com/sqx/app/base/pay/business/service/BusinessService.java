package com.sqx.app.base.pay.business.service;

import com.sqx.app.base.pay.domain.AliPayParam;
import com.sqx.app.base.pay.domain.BasePayParam;
import com.sqx.app.base.pay.domain.BusinessParam;

import java.math.BigDecimal;

/**
 * @author chengming
 * @since 2025/4/21
 */
public interface BusinessService {

    /**
     * 支付业务处理
     * @param payParam 支付参数
     */
    void process(BusinessParam payParam);

    /**
     * 退款业务
     * @param orderNo 订单号
     * @param tradeNo 流水号
     * @param amount 退款金额
     */
    void refund(String orderNo, String tradeNo, BigDecimal amount);
}
