package com.sqx.app.hairdresserItem.domain.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

/**
 * 发型师服务项目
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-06-27 09:48:24
 */
@Getter
@Setter
@TableName("lf_hairdresser_item")
@Schema(name = "HairdresserItem", description = "发型师服务项目")
public class HairdresserItem implements Serializable {

    private static final long serialVersionUID = 1L;
    @Schema(description = "id")
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    @Schema(description = "服务项目id")
    @TableField("item_id")
    private Long itemId;

    @Schema(description = "发型师id")
    @TableField("hairdresser_id")
    private Long hairdresserId;

}
