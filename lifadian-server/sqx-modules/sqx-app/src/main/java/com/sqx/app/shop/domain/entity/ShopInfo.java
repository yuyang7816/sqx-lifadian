package com.sqx.app.shop.domain.entity;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

/**
 * 店铺信息
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-06-26 14:27:01
 */
@Getter
@Setter
@TableName("lf_shop_info")
@Schema(name = "ShopInfo", description = "店铺信息")
public class ShopInfo implements Serializable {

    private static final long serialVersionUID = 1L;
    @Schema(description = "id")
    @TableId(value = "shop_id", type = IdType.AUTO)
    private Long shopId;

    @Schema(description = "用户id")
    private Long userId;

    @Schema(description = "店铺名称")
    @TableField("name")
    private String name;

    @Schema(description = "店铺图片")
    @TableField("img")
    private String img;

    @Schema(description = "轮播图")
    private String sliderImg;

    @Schema(description = "营业时间")
    @TableField("business_hours")
    private String businessHours;

    @Schema(description = "是否营业中  0未营业 1营业中 2待审核 3:审核拒绝")
    @TableField("status")
    private Integer status;

    @Schema(description = "审核理由")
    private String reason;

    @Schema(description = "联系电话")
    @TableField("contact")
    private String contact;

    @Schema(description = "店铺介绍")
    @TableField("description")
    private String description;

    @Schema(description = "纬度")
    @TableField("lat")
    private BigDecimal lat;

    @Schema(description = "经度")
    @TableField("lng")
    private BigDecimal lng;

    @Schema(description = "省")
    @TableField("province")
    private String province;

    @Schema(description = "市")
    @TableField("city")
    private String city;

    @Schema(description = "区")
    @TableField("district")
    private String district;

    @Schema(description = "详细地址")
    @TableField("address")
    private String address;

    @Schema(description = "店铺余额")
    private BigDecimal amount;

    @Schema(description = "创建时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @TableField(value = "create_time", fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    @Schema(description = "修改时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @TableField(value = "update_time", fill = FieldFill.UPDATE)
    private LocalDateTime updateTime;

}
