package com.sqx.app.hairdresserApply.domain.bo;

import com.sqx.common.mybatis.domain.PageParam ;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-09-15 16:11:45
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class HairdresserApplyPageBo extends PageParam {

    @Schema(description = "姓名")
    private String name;

    @Schema(description = "手机号")
    private String phone;

    @Schema(description = "工作年限")
    private Integer workYear;

    @Schema(description = "状态 1=待处理 2=已处理")
    private Integer status;
}
