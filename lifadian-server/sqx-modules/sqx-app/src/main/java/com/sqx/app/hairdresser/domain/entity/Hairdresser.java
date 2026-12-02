package com.sqx.app.hairdresser.domain.entity;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

import java.io.Serializable;
import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

/**
 * 发型师信息
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-06-26 15:54:46
 */
@Getter
@Setter
@TableName("lf_hairdresser")
@Schema(name = "Hairdresser", description = "发型师信息")
public class Hairdresser implements Serializable {

    private static final long serialVersionUID = 1L;
    @Schema(description = "id")
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    @Schema(description = "手机号")
    private String phone;

    @Schema(description = "店铺ID")
    @TableField("shop_id")
    private Long shopId;

    @Schema(description = "用户ID")
    private Long userId;

    @Schema(description = "发型师展示图片")
    @TableField("img")
    private String img;

    @Schema(description = "发型师名称")
    @TableField("name")
    private String name;

    @Schema(description = "发型师简介")
    @TableField("description")
    private String description;

    @Schema(description = "标签 逗号分隔")
    @TableField("tag")
    private String tag;

    @Schema(description = "发型师状态 0: 正常 1: 请假 2: 禁用 3:踢出")
    @TableField("status")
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
