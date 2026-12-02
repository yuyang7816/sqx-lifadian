package com.sqx.app.production.domain.bo;

import com.sqx.common.mybatis.domain.PageParam ;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-06-26 16:06:51
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class ProductionPageBo extends PageParam {

    @Schema(description = "发型师id")
    private Long hairdresserId;
}
