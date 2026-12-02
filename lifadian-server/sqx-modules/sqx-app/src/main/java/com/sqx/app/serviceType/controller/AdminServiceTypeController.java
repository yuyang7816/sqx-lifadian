package com.sqx.app.serviceType.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.app.serviceType.domain.vo.ServiceTypeVo;
import com.sqx.app.serviceType.domain.bo.ServiceTypeInfoBo;
import com.sqx.app.serviceType.domain.bo.ServiceTypePageBo;
import com.sqx.app.serviceType.domain.bo.ServiceTypeSaveBo;
import com.sqx.app.serviceType.domain.bo.ServiceTypeUpdateBo;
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
@Tag(name = "管理端-服务项目类型", description = "管理端-服务项目类型")
@RestController
@RequestMapping("/admin/serviceType")
public class AdminServiceTypeController {

    @Resource
    private ServiceTypeService serviceTypeService;

    /**
     * 保存
     */
    @Operation(summary = "保存")
    @PostMapping("save")
    public Result<Void> save(@RequestBody @Validated ServiceTypeSaveBo serviceTypeSaveBo) {
        serviceTypeService.saveInfo(serviceTypeSaveBo);
        return Result.success();
    }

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

    /**
     * 信息
     */
    @Operation(summary = "信息")
    @ApiResponse(content = @Content(schema = @Schema(implementation = ServiceTypeVo.class)))
    @PostMapping("info")
    public Result<ServiceTypeVo> info(@RequestBody @Validated ServiceTypeInfoBo serviceTypeInfoBo) {
        ServiceTypeVo vo = serviceTypeService.info(serviceTypeInfoBo);
        return Result.success(vo);
    }

    /**
     * 更新
     */
    @Operation(summary = "更新")
    @PostMapping("update")
    public Result<Void> update(@RequestBody @Validated ServiceTypeUpdateBo serviceTypeUpdateBo) {
        serviceTypeService.updateInfo(serviceTypeUpdateBo);
        return Result.success();
    }

    /**
     * 删除
     */
    @Operation(summary = "删除")
    @PostMapping("delete")
    public Result<Void> delete(@RequestBody @Validated ServiceTypeInfoBo serviceTypeInfoBo) {
        serviceTypeService.delete(serviceTypeInfoBo);
        return Result.success();
    }
}
