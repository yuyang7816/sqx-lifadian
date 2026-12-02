package com.sqx.app.card.userCard.db.mapper;

import com.sqx.app.card.userCard.domain.entity.UserCard;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;

import java.math.BigDecimal;

/**
 * <p>
 * 用户u礼卡 Mapper 接口
 * </p>
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-07-07 14:33:04
 */
public interface UserCardMapper extends BaseMapper<UserCard> {

    void decrBalance(@Param("userCardId") Long userCardId, @Param("userCardAmount") BigDecimal userCardAmount);

    void incrBalance(@Param("userCardId") Long userCardId, @Param("cardAmount") BigDecimal cardAmount);
}
