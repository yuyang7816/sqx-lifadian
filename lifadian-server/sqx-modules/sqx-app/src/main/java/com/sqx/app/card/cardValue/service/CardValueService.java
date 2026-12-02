package com.sqx.app.card.cardValue.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.app.card.cardValue.domain.bo.CardValueInfoBo;
import com.sqx.app.card.cardValue.domain.bo.CardValuePageBo;
import com.sqx.app.card.cardValue.domain.bo.CardValueSaveBo;
import com.sqx.app.card.cardValue.domain.bo.CardValueUpdateBo;
import com.sqx.app.card.cardValue.domain.vo.CardValueVo;

/**
 * u礼卡规格 服务类
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-07-07 14:06:17
 */
public interface CardValueService {

    void saveInfo(CardValueSaveBo cardValueSaveBo);

    IPage<CardValueVo> pageInfo(CardValuePageBo cardValuePageBo);

    CardValueVo info(CardValueInfoBo cardValueInfoBo);

    void updateInfo(CardValueUpdateBo cardValueUpdateBo);

    void delete(CardValueInfoBo cardValueInfoBo);
}
