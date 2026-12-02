package com.sqx.app.serviceItem.domain.entity;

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
 * 服务项目
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-06-27 09:46:43
 */
@Getter
@Setter
@TableName("lf_service_item")
@Schema(name = "ServiceItem", description = "服务项目")
public class ServiceItem implements Serializable {

    private static final long serialVersionUID = 1L;
    @Schema(description = "id")
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    @Schema(description = "店铺ID")
    @TableField("shop_id")
    private Long shopId;

    @Schema(description = "服务项目类型ID")
    private Long serviceTypeId;

    @Schema(description = "服务项目名称")
    @TableField("name")
    private String name;

    @Schema(description = "服务项目时长（分钟）")
    @TableField("item_duration")
    private Integer itemDuration;

    @Schema(description = "服务项目描述")
    @TableField("description")
    private String description;

    @Schema(description = "图片")
    @TableField("img")
    private String img;

    @Schema(description = "轮播图")
    private String slideImg;

    @Schema(description = "原价")
    @TableField("price")
    private BigDecimal price;

    @Schema(description = "会员价格")
    @TableField("vip_price")
    private BigDecimal vipPrice;

    @Schema(description = "状态 1=上架 2=下架")
    private Integer status;

    @Schema(description = "创建时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @TableField(value = "create_time", fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    @Schema(description = "更新时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @TableField(value = "update_time", fill = FieldFill.UPDATE)
    private LocalDateTime updateTime;

}
