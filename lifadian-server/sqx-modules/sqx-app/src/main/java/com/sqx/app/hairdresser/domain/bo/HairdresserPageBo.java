package com.sqx.app.hairdresser.domain.bo;

import com.sqx.common.mybatis.domain.PageParam ;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-06-26 15:54:46
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class HairdresserPageBo extends PageParam {

    @Schema(description = "店铺ID")
    private Long shopId;

    @Schema(description = "发型师名称")
    private String hairdresserName;

    @Schema(description = "状态")
    private Integer status;
}
