package com.sqx.app.feedback.db.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.sqx.app.feedback.domain.bo.FeedbackPageBo;
import com.sqx.app.feedback.domain.entity.Feedback;
import com.sqx.app.feedback.domain.vo.FeedbackVo;

/**
 * <p>
 * 意见反馈 服务类
 * </p>
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-08-06 15:53:00
 */
public interface IFeedbackService extends IService<Feedback> {

    IPage<FeedbackVo> pageInfo(Page<Feedback> initPage, FeedbackPageBo feedbackPageBo);
}
