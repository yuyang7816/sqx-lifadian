package com.sqx.app.card.cardValue.domain.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

import java.io.Serializable;
import java.math.BigDecimal;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

/**
 * u礼卡规格
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-07-07 14:06:17
 */
@Getter
@Setter
@TableName("lf_card_value")
@Schema(name = "CardValue", description = "u礼卡规格")
public class CardValue implements Serializable {

    private static final long serialVersionUID = 1L;
    @Schema(description = "id")
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    @Schema(description = "u礼卡id")
    @TableField("card_id")
    private Long cardId;

    @Schema(description = "价格")
    @TableField("price")
    private BigDecimal price;

    @Schema(description = "面值")
    @TableField("face_value")
    private BigDecimal faceValue;

}
