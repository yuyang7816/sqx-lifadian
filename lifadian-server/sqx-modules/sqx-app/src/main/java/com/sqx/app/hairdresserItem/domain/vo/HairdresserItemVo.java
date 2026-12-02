package com.sqx.app.hairdresserItem.domain.vo;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.sqx.app.hairdresserItem.domain.entity.HairdresserItem;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-06-27 09:48:24
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class HairdresserItemVo extends HairdresserItem{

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

    @Schema(description = "创建时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;

    @Schema(description = "更新时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime updateTime;
}
