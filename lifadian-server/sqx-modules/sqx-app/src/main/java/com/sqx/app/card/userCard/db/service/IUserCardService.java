package com.sqx.app.card.userCard.db.service;

import com.sqx.app.card.userCard.domain.entity.UserCard;
import com.baomidou.mybatisplus.extension.service.IService;

import java.math.BigDecimal;

/**
 * <p>
 * 用户u礼卡 服务类
 * </p>
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-07-07 14:33:04
 */
public interface IUserCardService extends IService<UserCard> {

    void decrBalance(Long userCardId, BigDecimal userCardAmount);

    void incrBalance(Long userCardId, BigDecimal cardAmount);
}
