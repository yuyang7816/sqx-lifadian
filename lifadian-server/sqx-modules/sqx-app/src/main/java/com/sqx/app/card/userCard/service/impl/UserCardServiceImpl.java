package com.sqx.app.card.userCard.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.app.card.userCard.domain.bo.*;
import com.sqx.app.card.userCard.domain.vo.UserCardVo;
import com.sqx.app.card.userCard.db.service.IUserCardService;
import com.sqx.app.card.userCard.domain.entity.UserCard;
import com.sqx.app.card.userCard.enums.UserCardStatus;
import com.sqx.app.card.userCard.service.UserCardService;
import com.sqx.common.core.exception.BizException;
import com.sqx.common.mybatis.utils.PageUtil;
import com.sqx.domain.db.entity.UserEntity;
import com.sqx.domain.db.service.IUserService;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * 用户u礼卡 服务实现类
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-07-07 14:33:04
 */
@Service
public class UserCardServiceImpl implements UserCardService {

    @Resource
    private IUserCardService iUserCardService;
    @Resource
    private IUserService iUserService;

    @Override
    public void saveInfo(UserCardSaveBo userCardSaveBo) {
        UserCard userCard = new UserCard();
        BeanUtils.copyProperties(userCardSaveBo, userCard);

        iUserCardService.save(userCard);
    }

    @Override
    public IPage<UserCardVo> pageInfo(UserCardPageBo userCardPageBo) {
        Page<UserCard> initPage = PageUtil.initPage(userCardPageBo.getPage(), userCardPageBo.getLimit());

        QueryWrapper<UserCard> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .eq(Objects.nonNull(userCardPageBo.getUserId()), UserCard::getUserId, userCardPageBo.getUserId())
                .orderByDesc(UserCard::getCreateTime);

        IPage<UserCard> iPage = iUserCardService.page(initPage, queryWrapper);
        List<UserCardVo> voList = new ArrayList<>();
        if (CollectionUtils.isNotEmpty(iPage.getRecords())) {
            for (UserCard record : iPage.getRecords()) {
                UserCardVo vo = new UserCardVo();
                BeanUtils.copyProperties(record, vo);

                voList.add(vo);
            }
        }

        IPage<UserCardVo> voIPage = PageUtil.copyPage(iPage, voList);
        return voIPage;
    }

    @Override
    public UserCardVo info(UserCardInfoBo userCardInfoBo) {
        UserCard userCard = iUserCardService.getById(userCardInfoBo.getId());
        if (Objects.isNull(userCard)) {
            throw new BizException("信息不存在");
        }

        UserCardVo vo = new UserCardVo();
        BeanUtils.copyProperties(userCard, vo);
        return vo;
    }

    @Override
    public void updateInfo(UserCardUpdateBo userCardUpdateBo) {
        UserCard userCard = new UserCard();
        BeanUtils.copyProperties(userCardUpdateBo, userCard);

        iUserCardService.updateById(userCard);
    }

    @Override
    public void delete(UserCardInfoBo userCardInfoBo) {
        iUserCardService.removeById(userCardInfoBo.getId());
    }

    @Override
    public void give(UserCardGiveBo userCardGiveBo) {
        UserCard userCard = iUserCardService.getById(userCardGiveBo.getId());
        if (Objects.isNull(userCard)) {
            throw new BizException("u礼卡不存在");
        }

        if (!Objects.equals(UserCardStatus.PENDING_BIND.getCode(), userCard.getStatus())) {
            throw new BizException("已被绑定，无法赠送");
        }

        if (Objects.nonNull(userCard.getGiveTime())) {
            throw new BizException("u礼卡只能赠送一次");
        }

        // 查询目标用户信息
        UserEntity userEntity = iUserService.getByPhone(userCardGiveBo.getTargetId());
        if (Objects.isNull(userEntity)) {
            throw new BizException("赠送人不存在");
        }

        // 修改用户u礼卡归属
        UpdateWrapper<UserCard> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda()
                .eq(UserCard::getId, userCardGiveBo.getId())
                .set(UserCard::getUserId, userEntity.getUserId())
                .set(UserCard::getGiverUserId, userCardGiveBo.getUserId())
                .set(UserCard::getStatus, UserCardStatus.BOUND.getCode())
                .set(UserCard::getGiveTime, LocalDateTime.now());

        iUserCardService.update(new UserCard(), updateWrapper);
    }

    @Override
    public void receive(UserCardReceiveBo userCardReceiveBo) {
        UserCard userCard = iUserCardService.getOne(new LambdaQueryWrapper<UserCard>()
                .eq(UserCard::getId, userCardReceiveBo.getId())
                .eq(UserCard::getUserId, userCardReceiveBo.getUserId())
        );
        if (Objects.isNull(userCard)) {
            throw new BizException("u礼卡信息不存在");
        }

        if (!Objects.equals(UserCardStatus.PENDING_RECEIVE.getCode(), userCard.getStatus())) {
            throw new BizException("不能领取u礼卡");
        }

        // 领取
        UpdateWrapper<UserCard> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda()
                .eq(UserCard::getId, userCardReceiveBo.getId())
                .eq(UserCard::getUserId, userCardReceiveBo.getUserId())
                .set(UserCard::getStatus, UserCardStatus.RECEIVED.getCode());

        iUserCardService.update(new UserCard(), updateWrapper);
    }

    @Override
    public void bind(UserCardBindBo userCardBindBo) {
        UserCard userCard = iUserCardService.getById(userCardBindBo.getCardId());
        if (Objects.isNull(userCard)) {
            throw new BizException("u礼卡不存在");
        }

        if (Objects.equals(UserCardStatus.BOUND.getCode(), userCard.getStatus())
                || Objects.equals(UserCardStatus.PENDING_RECEIVE.getCode(), userCard.getStatus())) {
            throw new BizException("不能绑定该u礼卡");
        }

        UpdateWrapper<UserCard> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda()
                .eq(UserCard::getId, userCardBindBo.getCardId())
                .eq(UserCard::getUserId, userCardBindBo.getUserId())
                .set(UserCard::getStatus, UserCardStatus.BOUND.getCode());

        iUserCardService.update(new UserCard(), updateWrapper);
    }
}
