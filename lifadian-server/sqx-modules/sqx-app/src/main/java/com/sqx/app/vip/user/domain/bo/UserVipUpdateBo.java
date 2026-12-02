package com.sqx.app.vip.user.domain.bo;

import lombok.Data;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;

/**
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-07-08 11:22:43
 */
@Data
public class UserVipUpdateBo {

    @Schema(description = "id")
    private Long id;

    @Schema(description = "用户id")
    private Long userId;

    @Schema(description = "会员id")
    private Long vipInfoId;

    @Schema(description = "会员类型 0:月 1:季 2:年")
    private Integer vipType;

    @Schema(description = "状态: 1: 正常 2: 已过期")
    private Boolean status;

    @Schema(description = "过期时间")
    private LocalDateTime expireTime;
}
