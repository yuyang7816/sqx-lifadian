package com.sqx.app.card.userCard.domain.entity;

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
 * 用户u礼卡
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-07-07 14:33:04
 */
@Getter
@Setter
@TableName("lf_user_card")
@Schema(name = "UserCard", description = "用户u礼卡")
public class UserCard implements Serializable {

    private static final long serialVersionUID = 1L;
    @Schema(description = "id")
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    @Schema(description = "用户id")
    @TableField("user_id")
    private Long userId;

    @Schema(description = "赠送者用户id")
    @TableField("giver_user_id")
    private Long giverUserId;

    @Schema(description = "u礼卡名称")
    @TableField("name")
    private String name;

    @Schema(description = "u礼卡封面")
    @TableField("img")
    private String img;

    @Schema(description = "面值")
    @TableField("face_value")
    private BigDecimal faceValue;

    @Schema(description = "价格")
    @TableField("price")
    private BigDecimal price;

    @Schema(description = "状态: 1: 待绑定 2:已绑定 3:待领取 4:已领取")
    @TableField("status")
    private Integer status;

    @Schema(description = "赠送时间")
    @TableField("give_time")
    private LocalDateTime giveTime;

    @Schema(description = "余额")
    private BigDecimal balance;

    @Schema(description = "创建时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @TableField(value = "create_time", fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    @Schema(description = "更新时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @TableField(value = "update_time", fill = FieldFill.UPDATE)
    private LocalDateTime updateTime;

}
