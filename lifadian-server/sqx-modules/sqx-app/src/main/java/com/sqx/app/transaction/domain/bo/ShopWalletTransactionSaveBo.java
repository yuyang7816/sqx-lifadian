package com.sqx.app.transaction.domain.bo;

import lombok.Data;
import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;

/**
 * @author 西安省钱兄网络科技有限公司
 * @since 2026-01-26 13:55:04
 */
@Data
public class ShopWalletTransactionSaveBo {

    @Schema(description = "id")
    private Long id;

    @Schema(description = "店铺ID")
    private Long shopId;

    @Schema(description = "金额")
    private BigDecimal amount;

    @Schema(description = "标题")
    private String title;

    @Schema(description = "内容")
    private String content;

    @Schema(description = "资金流向: 1=收入, 2=支出")
    private Integer direction;

    @Schema(description = "交易类型: 1=充值, 2=消费, 3=退款, 4=提现, 5=系统调整")
    private Integer transactionType;
}
