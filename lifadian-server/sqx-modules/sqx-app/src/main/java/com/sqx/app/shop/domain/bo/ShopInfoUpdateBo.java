package com.sqx.app.shop.domain.bo;

import lombok.Data;
import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;

/**
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-06-26 14:27:01
 */
@Data
public class ShopInfoUpdateBo {

    @Schema(description = "id")
    private Long shopId;

    @Schema(description = "用户id")
    private Long userId;

    @Schema(description = "店铺名称")
    private String name;

    @Schema(description = "店铺图片")
    private String img;

    @Schema(description = "轮播图")
    private String sliderImg;

    @Schema(description = "营业时间")
    private String businessHours;

    @Schema(description = "是否营业中  0未营业 1营业中 ")
    private Integer status;

    @Schema(description = "联系电话")
    private String contact;

    @Schema(description = "店铺介绍")
    private String description;

    @Schema(description = "纬度")
    private BigDecimal lat;

    @Schema(description = "经度")
    private BigDecimal lng;

    @Schema(description = "省")
    private String province;

    @Schema(description = "市")
    private String city;

    @Schema(description = "区")
    private String district;

    @Schema(description = "详细地址")
    private String address;
}
