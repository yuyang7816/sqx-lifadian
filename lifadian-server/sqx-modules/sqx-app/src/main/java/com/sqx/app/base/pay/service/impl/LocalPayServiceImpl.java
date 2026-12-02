package com.sqx.app.base.pay.service.impl;

import com.sqx.app.base.pay.business.service.BusinessService;
import com.sqx.app.base.pay.business.service.CallbackService;
import com.sqx.app.base.pay.domain.BusinessParam;
import com.sqx.app.base.pay.service.LocalPayService;
import com.sqx.app.wallet.db.mapper.UserMoneyDao;
import com.sqx.app.wallet.db.mapper.UserMoneyDetailsDao;
import com.sqx.app.wallet.db.service.IUserMoneyDetailsService;
import com.sqx.app.wallet.domain.entity.UserMoneyDetails;
import com.sqx.common.core.domain.Result;
import com.sqx.common.core.utils.GenUtil;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Objects;

/**
 * @author chengming
 * @since 2025/7/9
 */
@Service
public class LocalPayServiceImpl implements LocalPayService {

    @Autowired
    private BusinessService businessService;
    @Autowired
    private CallbackService callbackService;
    @Autowired
    private UserMoneyDao userMoneyDao;
    @Autowired
    private IUserMoneyDetailsService iUserMoneyDetailsService;

    @Override
    public Result<String> pay(BusinessParam param) {
        if (StringUtils.isBlank(param.getOrderNo())) {
            param.setOrderNo(GenUtil.genOrderNo());
        }

        businessService.process(param);
        callbackService.successProcess(param.getOrderNo(), param.getOrderNo());

        // 扣除余额
        userMoneyDao.decr(param.getUserId(), param.getAmount());

        // 记录余额信息
        saveUserMoneyDetails(param);

        return Result.success("");
    }

    private void saveUserMoneyDetails(BusinessParam param) {
        String title = "";
        Integer classify = 0;
        String content = "";
        if (Objects.equals(1, param.getBusinessType())) {
            title = "预约服务";
            classify = 2;
            content = "预约服务";
        } else if (Objects.equals(2, param.getBusinessType())) {
            title = "开通VIP";
            classify = 1;
            content = "开通VIP";
        } else if (Objects.equals(3, param.getBusinessType())) {
            title = "购买u礼卡";
            classify = 5;
            content = "购买u礼卡";
        }

        UserMoneyDetails userMoneyDetails = new UserMoneyDetails();
        userMoneyDetails.setUserId(param.getUserId());
        userMoneyDetails.setTitle(title);
        userMoneyDetails.setClassify(classify);
        userMoneyDetails.setType(2);
        userMoneyDetails.setState(2);
        userMoneyDetails.setMoney(param.getAmount());
        userMoneyDetails.setContent(content);
        iUserMoneyDetailsService.save(userMoneyDetails);
    }
}
