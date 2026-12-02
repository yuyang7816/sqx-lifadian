package com.sqx.app.withdrawal.domain.vo;

import com.sqx.app.withdrawal.domain.entity.Withdrawal;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-06-20 14:34:30
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class WithdrawalVo extends Withdrawal{

    @Schema(description = "账号名称")
    private String accountName;

    @Schema(description = "账户")
    private String accountNumber;

    @Schema(description = "用户名称")
    private String userName;

    @Schema(description = "用户手机号")
    private String phone;
}
