package com.sqx.app.serviceItem.domain.vo;

import com.sqx.app.serviceItem.domain.entity.ServiceItem;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-06-27 09:46:43
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class ServiceItemVo extends ServiceItem{

    @Schema(description = "服务类型名称")
    private String serviceTypeName;

    @Schema(description = "店铺名称")
    private String shopName;
}
