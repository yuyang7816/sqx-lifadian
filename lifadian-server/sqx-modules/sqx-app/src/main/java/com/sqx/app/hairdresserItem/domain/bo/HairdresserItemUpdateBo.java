package com.sqx.app.hairdresserItem.domain.bo;

import lombok.Data;
import io.swagger.v3.oas.annotations.media.Schema;

/**
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-06-27 09:48:24
 */
@Data
public class HairdresserItemUpdateBo {

    @Schema(description = "id")
    private Long id;
    @Schema(description = "服务项目id")
    private Long itemId;
    @Schema(description = "发型师id")
    private Long hairdresserId;
}
