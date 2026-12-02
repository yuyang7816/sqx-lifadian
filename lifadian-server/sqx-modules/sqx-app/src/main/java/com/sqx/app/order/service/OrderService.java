package com.sqx.app.order.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.app.order.domain.bo.*;
import com.sqx.app.order.domain.entity.Orders;
import com.sqx.app.order.domain.vo.OrdersVo;
import com.sqx.app.order.domain.vo.ShopOrderCountVO;

import java.util.List;

/**
 * 订单 服务类
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-07-07 10:09:56
 */
public interface OrderService {

    Orders saveInfo(OrderSaveBo orderSaveBo);

    IPage<OrdersVo> pageInfo(OrderPageBo orderPageBo);

    OrdersVo info(OrderInfoBo orderInfoBo);

    void updateInfo(OrderUpdateBo orderUpdateBo);

    void delete(OrderInfoBo orderInfoBo);

    void verify(OrderInfoBo orderInfoBo);

    void cancel(Long orderId);

    void refund(OrderRefundBo orderRefundBo);

    List<ShopOrderCountVO> shopOrderCount(Long shopId);
}
