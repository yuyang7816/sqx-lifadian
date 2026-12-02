package com.sqx.app.order.db.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.sqx.app.order.domain.entity.Orders;
import com.sqx.app.order.db.mapper.OrderMapper;
import com.sqx.app.order.db.service.IOrderService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sqx.app.order.domain.vo.ShopOrderCountVO;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * <p>
 * 订单 服务实现类
 * </p>
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-07-07 10:09:56
 */
@Service
public class IOrderServiceImpl extends ServiceImpl<OrderMapper, Orders> implements IOrderService {

    @Override
    public List<ShopOrderCountVO> shopOrderCount(Long shopId) {
        return this.baseMapper.shopOrderCount(shopId);
    }

    @Override
    public Orders getByOrderNo(String orderNo) {
        return this.getOne(new LambdaQueryWrapper<Orders>()
                .eq(Orders::getOrderNo, orderNo)
        );
    }
}
