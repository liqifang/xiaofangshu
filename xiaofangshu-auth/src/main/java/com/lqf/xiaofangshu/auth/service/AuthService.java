package com.lqf.xiaofangshu.auth.service;

import com.lqf.framework.common.response.Response;
import com.lqf.xiaofangshu.auth.model.vo.user.UpdatePasswordReqVO;
import com.lqf.xiaofangshu.auth.model.vo.user.UserLoginReqVO;
import com.lqf.xiaofangshu.auth.model.vo.user.UserLoginRspVO;

public interface AuthService {

    /**
     * 登录与注册
     *
     * @param userLoginReqVO
     * @return
     */
    Response<UserLoginRspVO> loginAndRegister(UserLoginReqVO userLoginReqVO);

    /**
     * 退出登录
     * @return
     */
    Response<?> logout();

    /**
     * 修改密码
     * @param updatePasswordReqVO
     * @return
     */
    Response<?> updatePassword(UpdatePasswordReqVO updatePasswordReqVO);
}
