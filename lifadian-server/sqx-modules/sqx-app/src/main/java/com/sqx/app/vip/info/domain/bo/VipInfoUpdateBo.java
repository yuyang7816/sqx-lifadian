package com.sqx.app.vip.info.domain.bo;

import lombok.Data;
import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;

/**
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-07-08 11:19:32
 */
@Data
public class VipInfoUpdateBo {

    @Schema(description = "id")
    private Long id;

    @Schema(description = "会员名称")
    private String name;

    @Schema(description = "会员类型0:月 1:季 2:年")
    private Integer type;

    @Schema(description = "会员价格")
    private BigDecimal price;

    @Schema(description = "原价")
    private BigDecimal originalPrice;

    @Schema(description = "会员折扣")
    private BigDecimal rate;
}
