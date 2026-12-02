package com.sqx.app.feedback.domain.vo;

import com.sqx.app.feedback.domain.entity.Feedback;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-08-06 15:53:00
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class FeedbackVo extends Feedback {

    @Schema(description = "用户名")
    private String userName;
}
