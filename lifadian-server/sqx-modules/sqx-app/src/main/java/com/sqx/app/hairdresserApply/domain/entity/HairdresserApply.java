package com.sqx.app.hairdresserApply.domain.entity;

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
 * 发型师申请
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-09-15 16:11:45
 */
@Getter
@Setter
@TableName("lf_hairdresser_apply")
@Schema(name = "HairdresserApply", description = "发型师申请")
public class HairdresserApply implements Serializable {

    private static final long serialVersionUID = 1L;
    @Schema(description = "id")
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    @Schema(description = "用户id")
    private Long userId;

    @Schema(description = "姓名")
    @TableField("name")
    private String name;

    @Schema(description = "手机号")
    @TableField("phone")
    private String phone;

    @Schema(description = "工作年限")
    @TableField("work_year")
    private Integer workYear;

    @Schema(description = "个人简介")
    @TableField("description")
    private String description;

    @Schema(description = "作品，逗号分割")
    @TableField("pic")
    private String pic;

    @Schema(description = "状态 1=待处理 2=已处理")
    @TableField("status")
    private Integer status;

    @Schema(description = "申请时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @TableField(value = "create_time", fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    @Schema(description = "更新时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @TableField(value = "update_time", fill = FieldFill.UPDATE)
    private LocalDateTime updateTime;

}
