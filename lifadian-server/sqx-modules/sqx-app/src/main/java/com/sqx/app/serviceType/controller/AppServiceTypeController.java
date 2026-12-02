package com.sqx.app.serviceType.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.app.serviceType.domain.bo.ServiceTypeInfoBo;
import com.sqx.app.serviceType.domain.bo.ServiceTypePageBo;
import com.sqx.app.serviceType.domain.bo.ServiceTypeSaveBo;
import com.sqx.app.serviceType.domain.bo.ServiceTypeUpdateBo;
import com.sqx.app.serviceType.domain.vo.ServiceTypeVo;
import com.sqx.app.serviceType.service.ServiceTypeService;
import com.sqx.common.core.domain.Result;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * 服务项目类型 前端控制器
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-06-27 10:28:50
 */
@Tag(name = "用户端-服务项目类型", description = "用户端-服务项目类型")
@RestController
@RequestMapping("/app/serviceType")
public class AppServiceTypeController {

    @Resource
    private ServiceTypeService serviceTypeService;

    /**
     * 列表
     */
    @Operation(summary = "列表")
    @ApiResponse(content = @Content(schema = @Schema(implementation = ServiceTypeVo.class)))
    @PostMapping("page")
    public Result<IPage<ServiceTypeVo>> page(@RequestBody @Validated ServiceTypePageBo serviceTypePageBo) {
        IPage<ServiceTypeVo> voIPage = serviceTypeService.pageInfo(serviceTypePageBo);
        return Result.success(voIPage);
    }
}
