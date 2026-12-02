package com.sqx.app.evaluate.domain.vo;

import com.sqx.app.evaluate.domain.entity.Evaluate;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-07-09 19:14:16
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class EvaluateVo extends Evaluate{

    @Schema(description = "订单编号")
    private String orderNo;

    @Schema(description = "用户名")
    private String userName;

    @Schema(description = "用户头像")
    private String avatar;

    @Schema(description = "理发师用户名")
    private String hairdresserName;
}
