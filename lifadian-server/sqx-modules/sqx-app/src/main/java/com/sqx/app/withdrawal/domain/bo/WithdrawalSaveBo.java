package com.sqx.app.withdrawal.domain.bo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import java.math.BigDecimal;

/**
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-06-20 14:34:30
 */
@Data
public class WithdrawalSaveBo {

    @Schema(description = "店铺id")
    private Long shopId;

    @Schema(description = "提现金额")
    private BigDecimal amount;

    @Schema(description = "提现方式 1支付宝 2微信")
    private Integer type;

    @Schema(description = "1=用户 2=店铺")
    private Integer userType;
}
