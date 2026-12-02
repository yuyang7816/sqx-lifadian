package com.sqx.app.production.domain.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 作品
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-06-26 16:06:51
 */
@Getter
@Setter
@TableName("lf_production")
@Schema(name = "Production", description = "作品")
public class Production implements Serializable {

    private static final long serialVersionUID = 1L;
    @Schema(description = "id")
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    @Schema(description = "店铺ID")
    @TableField("shop_id")
    private Long shopId;

    @Schema(description = "发型师ID")
    @TableField("hairdresser_id")
    private Long hairdresserId;

    @Schema(description = "作品标题")
    @TableField("title")
    private String title;

    @Schema(description = "作品图片")
    @TableField("img")
    private String img;

    @Schema(description = "排序")
    @TableField("sort")
    private Integer sort;

    @Schema(description = "创建时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @TableField(value = "create_time", fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    @Schema(description = "更新时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @TableField(value = "update_time", fill = FieldFill.UPDATE)
    private LocalDateTime updateTime;

}
