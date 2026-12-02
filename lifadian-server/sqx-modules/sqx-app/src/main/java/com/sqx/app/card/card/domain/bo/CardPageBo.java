package com.sqx.app.card.card.domain.bo;

import com.sqx.common.mybatis.domain.PageParam ;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-07-07 14:03:51
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class CardPageBo extends PageParam {
    @Schema(description = "名称")
    private String name;
}
