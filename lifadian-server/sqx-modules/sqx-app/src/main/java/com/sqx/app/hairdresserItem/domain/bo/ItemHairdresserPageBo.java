package com.sqx.app.hairdresserItem.domain.bo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.swing.*;

/**
 * @author chengming
 * @since 2025/9/15
 */
@Data
public class ItemHairdresserPageBo {

    @Schema(description = "服务项目id")
    private Long itemId;
}
