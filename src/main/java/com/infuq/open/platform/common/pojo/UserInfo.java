package com.infuq.open.platform.common.pojo;

import lombok.Builder;
import lombok.Data;

import java.util.List;


/**
 * 登录用户信息
 *
 * @author infuq
 */
@Data
@Builder
public class UserInfo {

    /**
     * 过期时间戳
     */
    private Long exp;

    /**
     * 用户名称
     */
    private String userName;

    /**
     * 用户ID
     */
    private Long userId;

    /**
     * 客户端ID
     */
    private String clientId;

    /**
     * 用户权限
     */
    private List<String> authorities;
}
