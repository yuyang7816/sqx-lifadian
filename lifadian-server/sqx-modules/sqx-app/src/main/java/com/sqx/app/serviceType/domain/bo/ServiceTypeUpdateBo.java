package com.sqx.app.serviceType.domain.bo;

import lombok.Data;
import io.swagger.v3.oas.annotations.media.Schema;

/**
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-06-27 10:28:50
 */
@Data
public class ServiceTypeUpdateBo {

    @Schema(description = "id")
    private Long id;
    @Schema(description = "服务类型名称")
    private String name;
}
