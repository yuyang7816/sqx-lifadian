package com.sqx.app.vip.info.domain.entity;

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
 * 会员信息
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-07-08 11:19:32
 */
@Getter
@Setter
@TableName("vip_info")
@Schema(name = "VipInfo", description = "会员信息")
public class VipInfo implements Serializable {

    private static final long serialVersionUID = 1L;
    @Schema(description = "id")
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    @Schema(description = "会员名称")
    @TableField("name")
    private String name;

    @Schema(description = "会员类型0:月 1:季 2:年")
    @TableField("type")
    private Integer type;

    @Schema(description = "会员价格")
    @TableField("price")
    private BigDecimal price;

    @Schema(description = "原价")
    private BigDecimal originalPrice;

    @TableField("rate")
    private BigDecimal rate;

    @Schema(description = "创建时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @TableField(value = "create_time", fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    @Schema(description = "更新时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @TableField(value = "update_time", fill = FieldFill.UPDATE)
    private LocalDateTime updateTime;

}
