package com.sqx.app.serviceItem.domain.bo;

import lombok.Data;
import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;

/**
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-06-27 09:46:43
 */
@Data
public class ServiceItemUpdateBo {

    @Schema(description = "id")
    private Long id;
    @Schema(description = "店铺ID")
    private Long shopId;
    @Schema(description = "服务项目类型ID")
    private Long serviceTypeId;
    @Schema(description = "服务项目名称")
    private String name;
    @Schema(description = "服务项目时长（分钟）")
    private Integer itemDuration;
    @Schema(description = "服务项目描述")
    private String description;
    @Schema(description = "图片")
    private String img;
    @Schema(description = "原价")
    private BigDecimal price;
    @Schema(description = "会员价格")
    private BigDecimal vipPrice;
    @Schema(description = "轮播图")
    private String slideImg;
}
