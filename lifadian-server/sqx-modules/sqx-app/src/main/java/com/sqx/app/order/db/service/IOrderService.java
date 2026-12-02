package com.sqx.app.order.db.service;

import com.sqx.app.order.domain.entity.Orders;
import com.baomidou.mybatisplus.extension.service.IService;
import com.sqx.app.order.domain.vo.ShopOrderCountVO;

import java.util.List;

/**
 * <p>
 * 订单 服务类
 * </p>
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-07-07 10:09:56
 */
public interface IOrderService extends IService<Orders> {

    List<ShopOrderCountVO> shopOrderCount(Long shopId);

    Orders getByOrderNo(String orderNo);
}
