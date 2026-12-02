package com.sqx.app.shop.domain.bo;

import com.sqx.common.mybatis.domain.PageParam ;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-06-26 14:27:01
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class ShopInfoPageBo extends PageParam {

    @Schema(description = "用户名称")
    private String userName;

    @Schema(description = "店铺名称")
    private String name;

    @Schema(description = "状态")
    private Integer status;
}
