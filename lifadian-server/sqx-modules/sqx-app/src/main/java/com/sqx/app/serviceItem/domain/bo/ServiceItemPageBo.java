package com.sqx.app.serviceItem.domain.bo;

import com.sqx.common.mybatis.domain.PageParam ;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-06-27 09:46:43
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class ServiceItemPageBo extends PageParam {

    @Schema(description = "店铺ID")
    private Long shopId;

    @Schema(description = "店铺名称")
    private String shopName;

    @Schema(description = "服务项目类型ID")
    private Long serviceTypeId;

    @Schema(description = "服务项目类型名称")
    private String serviceTypeName;

    @Schema(description = "服务名称")
    private String serviceName;

    @Schema(description = "状态")
    private Integer status;
}
