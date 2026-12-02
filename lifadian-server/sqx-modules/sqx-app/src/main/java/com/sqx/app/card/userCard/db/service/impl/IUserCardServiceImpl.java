package com.sqx.app.card.userCard.db.service.impl;

import com.sqx.app.card.userCard.domain.entity.UserCard;
import com.sqx.app.card.userCard.db.mapper.UserCardMapper;
import com.sqx.app.card.userCard.db.service.IUserCardService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.math.BigDecimal;

/**
 * <p>
 * 用户u礼卡 服务实现类
 * </p>
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-07-07 14:33:04
 */
@Service
public class IUserCardServiceImpl extends ServiceImpl<UserCardMapper, UserCard> implements IUserCardService {

    @Resource
    private UserCardMapper userCardMapper;

    @Override
    public void decrBalance(Long userCardId, BigDecimal userCardAmount) {
        userCardMapper.decrBalance(userCardId, userCardAmount);
    }

    @Override
    public void incrBalance(Long userCardId, BigDecimal cardAmount) {
        this.baseMapper.incrBalance(userCardId, cardAmount);
    }
}
