package com.sqx.app.evaluate.domain.bo;

import com.baomidou.mybatisplus.annotation.TableField;
import com.sqx.common.mybatis.domain.PageParam ;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-07-09 19:14:16
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class EvaluatePageBo extends PageParam {
    @Schema(description = "用户id")
    private Long userId;

    @Schema(description = "用户名")
    private String userName;

    @Schema(description = "订单id")
    private Long orderId;

    @Schema(description = "订单号")
    private String orderNo;

    @Schema(description = "理发师id")
    private Long hairdresserId;

    @Schema(description = "理发师名称")
    private String hairdresserName;

    @Schema(description = "评价内容")
    private String content;
}
