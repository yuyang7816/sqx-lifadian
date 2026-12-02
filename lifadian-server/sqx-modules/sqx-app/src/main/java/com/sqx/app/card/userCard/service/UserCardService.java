package com.sqx.app.card.userCard.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.app.card.userCard.domain.bo.*;
import com.sqx.app.card.userCard.domain.vo.UserCardVo;

/**
 * 用户u礼卡 服务类
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-07-07 14:33:04
 */
public interface UserCardService {

    void saveInfo(UserCardSaveBo userCardSaveBo);

    IPage<UserCardVo> pageInfo(UserCardPageBo userCardPageBo);

    UserCardVo info(UserCardInfoBo userCardInfoBo);

    void updateInfo(UserCardUpdateBo userCardUpdateBo);

    void delete(UserCardInfoBo userCardInfoBo);

    void give(UserCardGiveBo userCardGiveBo);

    void receive(UserCardReceiveBo userCardReceiveBo);

    void bind(UserCardBindBo userCardBindBo);
}
