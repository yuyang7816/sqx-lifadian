package com.sqx.app.card.cardValue.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.app.card.cardValue.domain.vo.CardValueVo;
import com.sqx.app.card.cardValue.db.service.ICardValueService;
import com.sqx.app.card.cardValue.domain.bo.CardValueInfoBo;
import com.sqx.app.card.cardValue.domain.bo.CardValuePageBo;
import com.sqx.app.card.cardValue.domain.bo.CardValueSaveBo;
import com.sqx.app.card.cardValue.domain.bo.CardValueUpdateBo;
import com.sqx.app.card.cardValue.domain.entity.CardValue;
import com.sqx.app.card.cardValue.service.CardValueService;
import com.sqx.common.core.exception.BizException;
import com.sqx.common.mybatis.utils.PageUtil;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * u礼卡规格 服务实现类
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-07-07 14:06:17
 */
@Service
public class CardValueServiceImpl implements CardValueService {

    @Resource
    private ICardValueService iCardValueService;

    @Override
    public void saveInfo(CardValueSaveBo cardValueSaveBo) {
        CardValue cardValue = new CardValue();
        BeanUtils.copyProperties(cardValueSaveBo, cardValue);

        iCardValueService.save(cardValue);
    }

    @Override
    public IPage<CardValueVo> pageInfo(CardValuePageBo cardValuePageBo) {
        Page<CardValue> initPage = PageUtil.initPage(cardValuePageBo.getPage(), cardValuePageBo.getLimit());

        QueryWrapper<CardValue> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .eq(Objects.nonNull(cardValuePageBo.getCardId()), CardValue::getCardId, cardValuePageBo.getCardId());

        IPage<CardValue> iPage = iCardValueService.page(initPage, queryWrapper);
        List<CardValueVo> voList = new ArrayList<>();
        if (CollectionUtils.isNotEmpty(iPage.getRecords())) {
            for (CardValue record : iPage.getRecords()) {
                CardValueVo vo = new CardValueVo();
                BeanUtils.copyProperties(record, vo);

                voList.add(vo);
            }
        }

        IPage<CardValueVo> voIPage = PageUtil.copyPage(iPage, voList);
        return voIPage;
    }

    @Override
    public CardValueVo info(CardValueInfoBo cardValueInfoBo) {
        CardValue cardValue = iCardValueService.getById(cardValueInfoBo.getId());
        if (Objects.isNull(cardValue)) {
            throw new BizException("信息不存在");
        }

        CardValueVo vo = new CardValueVo();
        BeanUtils.copyProperties(cardValue, vo);
        return vo;
    }

    @Override
    public void updateInfo(CardValueUpdateBo cardValueUpdateBo) {
        CardValue cardValue = new CardValue();
        BeanUtils.copyProperties(cardValueUpdateBo, cardValue);

        iCardValueService.updateById(cardValue);
    }

    @Override
    public void delete(CardValueInfoBo cardValueInfoBo) {
        iCardValueService.removeById(cardValueInfoBo.getId());
    }
}
