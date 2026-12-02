package com.sqx.app.order.domain.bo;

import com.sqx.common.mybatis.domain.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author chengming
 * @since 2026/1/26
 */
@Data
public class HairdresserOrderBO extends PageParam {

    @Schema(description = "理发师ID")
    private Long hairdresserId;

    @Schema(description = "状态")
    private Integer status;
}
