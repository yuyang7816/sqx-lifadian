package com.sqx.app.card.card.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.app.card.card.domain.bo.CardInfoBo;
import com.sqx.app.card.card.domain.bo.CardPageBo;
import com.sqx.app.card.card.domain.bo.CardSaveBo;
import com.sqx.app.card.card.domain.bo.CardUpdateBo;
import com.sqx.app.card.card.domain.vo.CardVo;

/**
 * u礼卡 服务类
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-07-07 14:03:51
 */
public interface CardService {

    void saveInfo(CardSaveBo cardSaveBo);

    IPage<CardVo> pageInfo(CardPageBo cardPageBo);

    CardVo info(CardInfoBo cardInfoBo);

    void updateInfo(CardUpdateBo cardUpdateBo);

    void delete(CardInfoBo cardInfoBo);
}
