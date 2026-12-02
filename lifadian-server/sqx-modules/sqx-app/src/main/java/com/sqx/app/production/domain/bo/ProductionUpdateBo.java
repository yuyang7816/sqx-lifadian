package com.sqx.app.production.domain.bo;

import lombok.Data;
import io.swagger.v3.oas.annotations.media.Schema;

/**
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-06-26 16:06:51
 */
@Data
public class ProductionUpdateBo {

    @Schema(description = "id")
    private Long id;
    @Schema(description = "店铺ID")
    private Long shopId;
    @Schema(description = "发型师ID")
    private Long hairdresserId;
    @Schema(description = "作品标题")
    private String title;
    @Schema(description = "作品图片")
    private String img;
    @Schema(description = "排序")
    private Integer sort;
}
