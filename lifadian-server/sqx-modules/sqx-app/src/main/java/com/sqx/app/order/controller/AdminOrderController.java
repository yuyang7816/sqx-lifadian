package com.sqx.app.order.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.app.order.domain.bo.*;
import com.sqx.app.order.domain.entity.Orders;
import com.sqx.app.order.domain.vo.OrdersVo;
import com.sqx.app.order.domain.vo.ShopOrderCountVO;
import com.sqx.app.order.service.OrderService;
import com.sqx.common.core.domain.Result;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

/**
 * 订单 前端控制器
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-07-07 10:09:56
 */
@Tag(name = "管理端-订单", description = "管理端-订单")
@RestController
@RequestMapping("/admin/order")
public class AdminOrderController {

    @Resource
    private OrderService orderService;

    /**
     * 保存
     */
    @Operation(summary = "保存")
    @PostMapping("save")
    public Result<Orders> save(@RequestBody @Validated OrderSaveBo orderSaveBo) {
        Orders orders = orderService.saveInfo(orderSaveBo);
        return Result.success(orders);
    }

    /**
     * 列表
     */
    @Operation(summary = "列表")
    @ApiResponse(content = @Content(schema = @Schema(implementation = OrdersVo.class)))
    @PostMapping("page")
    public Result<IPage<OrdersVo>> page(@RequestBody @Validated OrderPageBo orderPageBo) {
        IPage<OrdersVo> voIPage = orderService.pageInfo(orderPageBo);
        return Result.success(voIPage);
    }

    /**
     * 信息
     */
    @Operation(summary = "信息")
    @ApiResponse(content = @Content(schema = @Schema(implementation = OrdersVo.class)))
    @PostMapping("info")
    public Result<OrdersVo> info(@RequestBody @Validated OrderInfoBo orderInfoBo) {
        OrdersVo vo = orderService.info(orderInfoBo);
        return Result.success(vo);
    }

    /**
     * 更新
     */
    @Operation(summary = "更新")
    @PostMapping("update")
    public Result<Void> update(@RequestBody @Validated OrderUpdateBo orderUpdateBo) {
        orderService.updateInfo(orderUpdateBo);
        return Result.success();
    }

    /**
     * 删除
     */
    @Operation(summary = "删除")
    @PostMapping("delete")
    public Result<Void> delete(@RequestBody @Validated OrderInfoBo orderInfoBo) {
        orderService.delete(orderInfoBo);
        return Result.success();
    }

    @Operation(summary = "核销订单")
    @PostMapping("verify")
    public Result<Void> verify(@RequestBody @Validated OrderInfoBo orderInfoBo) {
        orderService.verify(orderInfoBo);
        return Result.success();
    }

    @Operation(summary = "取消订单")
    @GetMapping("cancel")
    public Result<Void> cancel(Long orderId) {
        orderService.cancel(orderId);
        return Result.success();
    }

    @Operation(summary = "退款")
    @PostMapping("refund")
    public Result<Void> refund(@RequestBody @Validated OrderRefundBo orderRefundBo) {
        orderService.refund(orderRefundBo);
        return Result.success();
    }

    @Operation(summary = "店铺服务订单数量")
    @GetMapping("shopOrderCount")
    public Result<List<ShopOrderCountVO>> shopOrderCount(@RequestParam("shopId") Long shopId) {
        List<ShopOrderCountVO> voList = orderService.shopOrderCount(shopId);
        return Result.success(voList);
    }
}
