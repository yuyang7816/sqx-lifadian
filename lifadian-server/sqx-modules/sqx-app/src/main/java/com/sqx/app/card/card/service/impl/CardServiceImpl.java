package com.sqx.app.card.card.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.app.card.card.domain.vo.CardVo;
import com.sqx.app.card.card.db.service.ICardService;
import com.sqx.app.card.card.domain.bo.CardInfoBo;
import com.sqx.app.card.card.domain.bo.CardPageBo;
import com.sqx.app.card.card.domain.bo.CardSaveBo;
import com.sqx.app.card.card.domain.bo.CardUpdateBo;
import com.sqx.app.card.card.domain.entity.Card;
import com.sqx.app.card.card.service.CardService;
import com.sqx.app.card.cardValue.db.service.ICardValueService;
import com.sqx.app.card.cardValue.domain.entity.CardValue;
import com.sqx.common.core.exception.BizException;
import com.sqx.common.mybatis.utils.PageUtil;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * u礼卡 服务实现类
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-07-07 14:03:51
 */
@Service
public class CardServiceImpl implements CardService {

    @Resource
    private ICardService iCardService;
    @Resource
    private ICardValueService iCardValueService;

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void saveInfo(CardSaveBo cardSaveBo) {
        Card card = new Card();
        BeanUtils.copyProperties(cardSaveBo, card);

        iCardService.save(card);

        if (CollectionUtils.isNotEmpty(cardSaveBo.getCardValueList())) {
            cardSaveBo.getCardValueList().forEach(cardValue -> {
                cardValue.setCardId(card.getId());
            });

            iCardValueService.saveBatch(cardSaveBo.getCardValueList());
        }
    }

    @Override
    public IPage<CardVo> pageInfo(CardPageBo cardPageBo) {
        Page<Card> initPage = PageUtil.initPage(cardPageBo.getPage(), cardPageBo.getLimit());

        QueryWrapper<Card> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .like(StringUtils.isNotBlank(cardPageBo.getName()), Card::getName, cardPageBo.getName())
                .orderByDesc(Card::getCreateTime);

        IPage<Card> iPage = iCardService.page(initPage, queryWrapper);
        List<CardVo> voList = new ArrayList<>();
        if (CollectionUtils.isNotEmpty(iPage.getRecords())) {



            for (Card record : iPage.getRecords()) {
                CardVo vo = new CardVo();
                BeanUtils.copyProperties(record, vo);

                voList.add(vo);
            }
        }

        IPage<CardVo> voIPage = PageUtil.copyPage(iPage, voList);
        return voIPage;
    }

    @Override
    public CardVo info(CardInfoBo cardInfoBo) {
        Card card = iCardService.getById(cardInfoBo.getId());
        if (Objects.isNull(card)) {
            throw new BizException("信息不存在");
        }

        // u礼卡规格
        QueryWrapper<CardValue> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(CardValue::getCardId, cardInfoBo.getId());
        List<CardValue> cardValueList = iCardValueService.list(queryWrapper);

        CardVo vo = new CardVo();
        BeanUtils.copyProperties(card, vo);
        vo.setCardValueList(cardValueList);
        return vo;
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void updateInfo(CardUpdateBo cardUpdateBo) {
        Card card = new Card();
        BeanUtils.copyProperties(cardUpdateBo, card);

        iCardService.updateById(card);

        if (CollectionUtils.isNotEmpty(cardUpdateBo.getCardValueList())) {
            iCardValueService.remove(new LambdaQueryWrapper<CardValue>()
                    .eq(CardValue::getCardId, cardUpdateBo.getId())
            );

            iCardValueService.saveBatch(cardUpdateBo.getCardValueList());
        }
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(CardInfoBo cardInfoBo) {
        iCardService.removeById(cardInfoBo.getId());
        iCardValueService.remove(new LambdaQueryWrapper<CardValue>()
                .eq(CardValue::getCardId, cardInfoBo.getId())
        );
    }
}
