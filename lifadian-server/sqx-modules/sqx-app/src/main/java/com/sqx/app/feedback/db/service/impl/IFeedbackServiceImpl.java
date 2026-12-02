package com.sqx.app.feedback.db.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sqx.app.feedback.db.mapper.FeedbackMapper;
import com.sqx.app.feedback.db.service.IFeedbackService;
import com.sqx.app.feedback.domain.bo.FeedbackPageBo;
import com.sqx.app.feedback.domain.entity.Feedback;
import com.sqx.app.feedback.domain.vo.FeedbackVo;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 意见反馈 服务实现类
 * </p>
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-08-06 15:53:00
 */
@Service
public class IFeedbackServiceImpl extends ServiceImpl<FeedbackMapper, Feedback> implements IFeedbackService {

    @Override
    public IPage<FeedbackVo> pageInfo(Page<Feedback> initPage, FeedbackPageBo feedbackPageBo) {
        return this.baseMapper.pageInfo(initPage, feedbackPageBo);
    }
}
