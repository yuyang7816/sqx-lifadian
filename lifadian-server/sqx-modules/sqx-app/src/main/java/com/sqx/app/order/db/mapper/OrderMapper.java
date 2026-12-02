package com.sqx.app.order.db.mapper;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.app.order.domain.bo.OrderPageBo;
import com.sqx.app.order.domain.entity.Orders;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.sqx.app.order.domain.vo.OrdersVo;
import com.sqx.app.order.domain.vo.ShopOrderCountVO;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * <p>
 * 订单 Mapper 接口
 * </p>
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-07-07 10:09:56
 */
public interface OrderMapper extends BaseMapper<Orders> {

    IPage<OrdersVo> page(Page<Orders> initPage, @Param("param") OrderPageBo orderPageBo);

    OrdersVo info(@Param("id") Long id);

    List<ShopOrderCountVO> shopOrderCount(@Param("shopId") Long shopId);
}
