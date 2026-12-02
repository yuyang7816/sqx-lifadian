package com.sqx.app.evaluate.domain.bo;

import lombok.Data;
import io.swagger.v3.oas.annotations.media.Schema;

/**
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-07-09 19:14:16
 */
@Data
public class EvaluateUpdateBo {

    @Schema(description = "id")
    private Long id;

    @Schema(description = "用户id")
    private Long userId;

    @Schema(description = "订单id")
    private Long orderId;

    @Schema(description = "评分")
    private Integer rate;

    @Schema(description = "评价内容")
    private String content;

    @Schema(description = "评价图片 逗号分割")
    private String img;
}
