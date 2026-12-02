package com.sqx.app.serviceItem.db.mapper;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.app.serviceItem.domain.bo.ServiceItemPageBo;
import com.sqx.app.serviceItem.domain.entity.ServiceItem;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.sqx.app.serviceItem.domain.vo.ServiceItemVo;
import com.sqx.app.serviceItem.domain.vo.ShopServiceItemCountVO;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * <p>
 * 服务项目 Mapper 接口
 * </p>
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-06-27 09:46:43
 */
public interface ServiceItemMapper extends BaseMapper<ServiceItem> {

    IPage<ServiceItemVo> pageInfo(Page<ServiceItem> initPage, @Param("param") ServiceItemPageBo serviceItemPageBo);

    List<ShopServiceItemCountVO> shopServiceItemCount(@Param("shopId") Long shopId);
}
