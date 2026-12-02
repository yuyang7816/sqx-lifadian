package com.sqx.app.hairdresser.domain.bo;

import com.sqx.common.mybatis.domain.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author chengming
 * @since 2025/6/27
 */
@Data
public class HairdresserPageByItemBo extends PageParam {

    @Schema(description = "服务项目ID")
    private Long itemId;

    @Schema(description = "发型师名称")
    private String name;
}
