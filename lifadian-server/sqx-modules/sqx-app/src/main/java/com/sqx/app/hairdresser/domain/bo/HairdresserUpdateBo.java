package com.sqx.app.hairdresser.domain.bo;

import lombok.Data;
import io.swagger.v3.oas.annotations.media.Schema;

import java.util.List;

/**
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-06-26 15:54:46
 */
@Data
public class HairdresserUpdateBo {

    @Schema(description = "id")
    private Long id;

    @Schema(description = "店铺ID")
    private Long shopId;

    @Schema(description = "发型师展示图片")
    private String img;

    @Schema(description = "发型师名称")
    private String name;

    @Schema(description = "发型师简介")
    private String description;

    @Schema(description = "标签 逗号分隔")
    private String tag;

    @Schema(description = "手机号")
    private String phone;

    @Schema(description = "服务id列表")
    private List<Long> itemIds;

    @Schema(description = "作品展示")
    private List<ProductionItem> productionItems;

    @Data
    public static class ProductionItem {
        @Schema(description = "标题")
        private String title;

        @Schema(description = "图片")
        private String img;

        @Schema(description = "排序")
        private Integer sort;
    }
}
