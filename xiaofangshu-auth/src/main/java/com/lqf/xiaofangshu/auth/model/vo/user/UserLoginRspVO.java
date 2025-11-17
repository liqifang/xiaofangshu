package com.lqf.xiaofangshu.auth.model.vo.user;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author: 李启仿
 * @date: 2025/11/17
 * @description: 用户登录返回
 */

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserLoginRspVO {
    private Object userId;
    private String tokenValue;
}
