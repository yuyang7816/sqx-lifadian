package com.sqx.common.pay.platform.wechat;

import com.github.binarywang.wxpay.bean.request.BaseWxPayRequest;
import com.github.binarywang.wxpay.bean.request.WxPayRefundRequest;
import com.github.binarywang.wxpay.bean.request.WxPayUnifiedOrderRequest;
import com.github.binarywang.wxpay.bean.result.WxPayRefundResult;
import com.github.binarywang.wxpay.config.WxPayConfig;
import com.github.binarywang.wxpay.exception.WxPayException;
import com.github.binarywang.wxpay.service.WxPayService;
import com.github.binarywang.wxpay.service.impl.WxPayServiceImpl;
import com.sqx.common.pay.platform.wechat.domain.WxPayConfigParam;
import com.sqx.common.pay.platform.wechat.utils.WxPayConfigUtil;
import org.checkerframework.checker.signature.qual.InternalForm;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.math.BigDecimal;

/**
 * @author chengming
 * @since 2025/4/18
 */

public class WechatPay {
    private static final Logger logger = LoggerFactory.getLogger(WechatPay.class);

    /**
     * 拉起微信支付
     *
     * @param outTradeNo       订单号
     * @param amount           金额
     * @param subject          订单标题
     * @param wxPayConfigParam 微信支付配置参数
     * @return 跳转链接
     */
    public static <T> T pay(String outTradeNo, String amount, String subject, WxPayConfigParam wxPayConfigParam) throws WxPayException {
        WxPayConfig payConfig = WxPayConfigUtil.getWxPayConfig(wxPayConfigParam);
        WxPayService wxPayService = new WxPayServiceImpl();
        wxPayService.setConfig(payConfig);

        WxPayUnifiedOrderRequest orderRequest = new WxPayUnifiedOrderRequest();
        orderRequest.setBody(subject);
        orderRequest.setOutTradeNo(outTradeNo);
        orderRequest.setTotalFee(BaseWxPayRequest.yuanToFen(amount)); //元转成分
        orderRequest.setSpbillCreateIp("127.0.0.1");
        orderRequest.setOpenid(wxPayConfigParam.getOpenId());

        return wxPayService.createOrder(orderRequest);
    }

    public static void refund(String outTradeNo, String tradeNo, BigDecimal amount, WxPayConfigParam wxPayConfigParam) throws WxPayException {
        WxPayConfig payConfig = WxPayConfigUtil.getWxPayConfig(wxPayConfigParam);
        WxPayService wxPayService = new WxPayServiceImpl();
        wxPayService.setConfig(payConfig);

        WxPayRefundRequest refundRequest = new WxPayRefundRequest();
        refundRequest.setOutTradeNo(outTradeNo);
        refundRequest.setOutRefundNo(outTradeNo);
        refundRequest.setTransactionId(tradeNo);
        refundRequest.setTotalFee(BaseWxPayRequest.yuan2Fen(amount));
        refundRequest.setRefundFee(BaseWxPayRequest.yuan2Fen(amount));

        WxPayRefundResult refundResult = wxPayService.refund(refundRequest);

        //判断退款信息是否正确
        if (!"SUCCESS".equals(refundResult.getReturnCode())
                || !"SUCCESS".equals(refundResult.getResultCode())) {
            throw new WxPayException(refundResult.getReturnMsg());
        }
    }
}
