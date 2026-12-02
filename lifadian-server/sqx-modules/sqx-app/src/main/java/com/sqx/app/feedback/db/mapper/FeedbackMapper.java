package com.sqx.app.feedback.db.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.app.feedback.domain.bo.FeedbackPageBo;
import com.sqx.app.feedback.domain.entity.Feedback;
import com.sqx.app.feedback.domain.vo.FeedbackVo;

/**
 * <p>
 * 意见反馈 Mapper 接口
 * </p>
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-08-06 15:53:00
 */
public interface FeedbackMapper extends BaseMapper<Feedback> {

    IPage<FeedbackVo> pageInfo(Page<Feedback> initPage, FeedbackPageBo feedbackPageBo);
}
