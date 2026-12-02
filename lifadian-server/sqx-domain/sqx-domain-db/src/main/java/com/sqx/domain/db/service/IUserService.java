package com.sqx.domain.db.service;


import com.baomidou.mybatisplus.extension.service.IService;
import com.sqx.domain.db.entity.UserEntity;

import javax.validation.constraints.NotBlank;
import java.time.LocalDateTime;
import java.util.List;


/**
 * 用户
 *
 * @author fang
 * @date 2021/2/27
 */
public interface IUserService extends IService<UserEntity> {

    UserEntity getByOpenId(String openid);

    UserEntity getByPhone(String phone);

    Boolean checkExistsByPhone(String phone);
}
