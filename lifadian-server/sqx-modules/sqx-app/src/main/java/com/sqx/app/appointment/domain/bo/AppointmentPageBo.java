package com.sqx.app.appointment.domain.bo;

import com.baomidou.mybatisplus.annotation.TableField;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.sqx.common.mybatis.domain.PageParam ;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDate;

/**
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-06-27 09:50:04
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class AppointmentPageBo extends PageParam {

    @Schema(description = "用户ID")
    private Long userId;

    @Schema(description = "用户姓名")
    private String userName;

    @Schema(description = "店铺ID")
    private Long shopId;

    @Schema(description = "店铺名称")
    private String shopName;

    @Schema(description = "发型师ID")
    private Long hairdresserId;

    @Schema(description = "发型师名称")
    private String hairdresserName;

    @Schema(description = "服务项目ID")
    private Long itemId;

    @Schema(description = "服务项目名称")
    private String itemName;

    @Schema(description = "起始日期")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate startDate;

    @Schema(description = "结束日期")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate endDate;

    @Schema(description = "预约状态 1: 正常 2:取消 3: 待支付")
    private Integer status;

}
