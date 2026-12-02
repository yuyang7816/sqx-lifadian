package com.sqx.app.shop.domain.vo;

import com.sqx.app.shop.domain.entity.ShopInfo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-06-26 14:27:01
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class ShopInfoVo extends ShopInfo{

    @Schema(description = "用户名")
    private String userName;

    @Schema(description = "手机号")
    private String phone;

    @Schema(description = "头像")
    private String avatar;

}
