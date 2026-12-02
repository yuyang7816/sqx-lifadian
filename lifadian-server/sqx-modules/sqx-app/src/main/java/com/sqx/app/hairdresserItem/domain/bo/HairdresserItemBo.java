package com.sqx.app.hairdresserItem.domain.bo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author chengming
 * @since 2025/12/17
 */
@Data
public class HairdresserItemBo {

    @Schema(description = "理发师ID")
    private Long hairdresserId;

    @Schema(description = "项目ID")
    private Long itemId;
}
