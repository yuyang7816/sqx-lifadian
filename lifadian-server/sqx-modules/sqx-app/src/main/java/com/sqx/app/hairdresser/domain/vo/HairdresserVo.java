package com.sqx.app.hairdresser.domain.vo;

import com.sqx.app.hairdresser.domain.entity.Hairdresser;
import com.sqx.app.production.domain.entity.Production;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalTime;
import java.util.List;

/**
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-06-26 15:54:46
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class HairdresserVo extends Hairdresser{

    @Schema(description = "作品列表")
    private List<Production> productionList;

    @Schema(description = "预约次数")
    private Long appointmentCount;

    @Schema(description = "最早可预约时间")
    private LocalTime appointmentTime;

    @Schema(description = "作品数")
    private Long productionCount;

    @Schema(description = "店铺名称")
    private String shopName;

    @Schema(description = "头像")
    private String avatar;
}
