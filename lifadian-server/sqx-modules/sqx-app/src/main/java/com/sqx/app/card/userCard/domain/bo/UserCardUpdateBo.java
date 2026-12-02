package com.sqx.app.card.userCard.domain.bo;

import lombok.Data;
import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-07-07 14:33:04
 */
@Data
public class UserCardUpdateBo {

    @Schema(description = "id")
    private Long id;
    @Schema(description = "用户id")
    private Long userId;
    @Schema(description = "赠送者用户id")
    private Long giverUserId;
    @Schema(description = "u礼卡名称")
    private String name;
    @Schema(description = "u礼卡封面")
    private String img;
    @Schema(description = "面值")
    private BigDecimal faceValue;
    @Schema(description = "价格")
    private BigDecimal price;
    @Schema(description = "状态: 1: 待绑定 2:已绑定 3:待领取 4:已领取")
    private Integer status;
    @Schema(description = "赠送时间")
    private LocalDateTime giveTime;
    @Schema(description = "创建时间")
    private LocalDateTime createTime;
    @Schema(description = "更新时间")
    private LocalDateTime updateTime;
}
