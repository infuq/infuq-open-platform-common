package com.infuq.open.platform.common.constant;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;

/**
 * 权限相关常量定义
 *
 * @author infuq
 */
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class AuthConstant {

    /**
     * JWT存储权限前缀
     */
    public static final String AUTHORITY_PREFIX = "ROLE_";

    /**
     * JWT存储权限属性
     */
    public static final String AUTHORITY_CLAIM_NAME = "authorities";

    /**
     * 平台管理client_id
     * 秘钥：9NHKT0H3Y59S7FQLN2TUNKFL6Y9GWOH6
     */
    public static final String ADMIN_CLIENT_ID = "NOTVZJ2G";

    /**
     * 开放管理client_id
     * 秘钥：MLK1608YWIHPCT2Y6F76TL3W8DDDRBVH
     */
    public static final String OPEN_CLIENT_ID = "QE4Q7BXI";

    /**
     * 平台管理接口路径匹配
     */
    public static final String ADMIN_URL_PATTERN = "/backstage/**";

    /**
     * Redis缓存权限规则key
     */
    public static final String RESOURCE_ROLES_MAP_KEY = "auth:resourceRolesMap";

    /**
     * 认证信息Http请求头
     */
    public static final String JWT_TOKEN_HEADER = "Authorization";

    /**
     * JWT令牌前缀
     */
    public static final String JWT_TOKEN_PREFIX = "Bearer ";

    /**
     * 用户信息Http请求头
     */
    public static final String USER_TOKEN_HEADER = "user";

    /**
     * 用户token缓存前缀
     */
    public static final String USER_TOKEN_CACHE_PREFIX = "user:token:";

    /**
     * 黑名单规则key
     */
    public static final String BLACK_LIST_MAP_KEY = "blackListMap";

    /**
     * 短信验证码key
     */
    public static final String VERIFY_CODE_PREFIX = "verifyCode:";


}
