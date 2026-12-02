package com.sqx.app.base.user.domain.vo;

import com.sqx.app.vip.user.domain.vo.UserVipVo;
import com.sqx.domain.db.entity.UserEntity;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author chengming
 * @since 2025/7/8
 */
@Data
public class UserVo extends UserEntity {

    @Schema(description = "用户vip信息")
    private UserVipVo userVip;

    @Schema(description = "用户余额")
    private BigDecimal money;
}
