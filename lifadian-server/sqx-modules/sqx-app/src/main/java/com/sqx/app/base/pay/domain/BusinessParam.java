package com.sqx.app.base.pay.domain;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.util.Map;

/**
 * @author chengming
 * @since 2025/4/22
 *
 * 业务参数
 */
@Data
public class BusinessParam {

    @Schema(description = "用户ID")
    private Long userId;

    @Schema(description = "订单编号")
    private String orderNo;

    @Schema(description = "支付平台 1微信 2支付宝 3paypal 4stripe 5余额")
    private String platform;

    @NotNull(message = "业务类型不能为空")
    @Schema(name = "businessType", description = "业务类型 1：预约服务 2：开通vip 3: 购买u礼卡 4: 充值余额")
    private Integer businessType;

    @NotBlank(message = "支付成功后重定向uri不能为空")
    @Schema(name = "redirectUri", description = "支付成功后重定向uri")
    private String redirectUri;

    @NotNull(message = "订单金额不能为空")
    @Schema(name = "amount", description = "订单金额")
    private BigDecimal amount;

    @Schema(description = "应付金额")
    private BigDecimal payableAmount;

    @NotBlank(message = "交易类型不能为空")
    @Schema(description = "交易类型 JSAPI-公众号支付 NATIVE-原生扫码支付 APP-app支付")
    private String tradeType;

    @Schema(description = "微信支付参数（微信支付时必填）")
    private WxPayParam wxPayParam;

    @Schema(description = "客户端ID")
    private String clientId;

    @Schema(description = "openId")
    private String openId;

    /* 其他业务参数 */
    @Schema(description = "其他业务参数")
    private Map<String, Object> extensions;
}
