package com.sqx.app.hairdresserApply.domain.bo;

import lombok.Data;
import io.swagger.v3.oas.annotations.media.Schema;

/**
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-09-15 16:11:45
 */
@Data
public class HairdresserApplySaveBo {

    @Schema(description = "用户id")
    private Long userId;

    @Schema(description = "姓名")
    private String name;

    @Schema(description = "手机号")
    private String phone;

    @Schema(description = "工作年限")
    private Integer workYear;

    @Schema(description = "个人简介")
    private String description;

    @Schema(description = "作品，逗号分割")
    private String pic;

}
