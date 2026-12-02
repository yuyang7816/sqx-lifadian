package com.sqx.app.vip.equity.domain.bo;

import lombok.Data;
import io.swagger.v3.oas.annotations.media.Schema;

/**
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-07-08 11:24:38
 */
@Data
public class VipEquityUpdateBo {

    @Schema(description = "id")
    private Long id;

    @Schema(description = "权益名称")
    private String name;

    @Schema(description = "权益图片")
    private String img;
}
