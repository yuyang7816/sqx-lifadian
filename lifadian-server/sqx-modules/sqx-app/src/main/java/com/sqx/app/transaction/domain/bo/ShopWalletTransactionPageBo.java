package com.sqx.app.transaction.domain.bo;

import com.sqx.common.mybatis.domain.PageParam ;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author 西安省钱兄网络科技有限公司
 * @since 2026-01-26 13:55:04
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class ShopWalletTransactionPageBo extends PageParam {

    @Schema(description = "商户ID")
    private Long shopId;
}
