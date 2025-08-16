package com.infuq.open.platform.common.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 系统响应错误信息枚举
 *
 * @author infuq
 */
@Getter
@AllArgsConstructor
public enum ExceptionResultEnum {

    LOGIN_SUCCESS(200, "登录成功"),

    UNAUTHORIZED(401, "暂未登录"),

    FORBIDDEN(403, "没有相关权限"),

    INVALID_REQUEST_PATH(404, "无效请求路径"),

    TOKE_EXPIRED(420, "Token已过期"),

    REFRESH_TOKEN_EXPIRED(421, "Refresh_token不合法或已过期"),

    TOKEN_ILLEGAL(422, "Token不合法"),

    LIMIT_FLOW_ERROR(429, "请求频繁，请稍后重试"),

    BLACK_LIST_LIMIT_ERROR(430, "已被列入黑名单，禁止访问"),

    OPEN_FEIGN_ERROR(503, "网络异常，请稍后重试"),

    CLIENT_AUTHENTICATION_FAILED(1001, "客户端认证失败"),

    UNSUPPORTED_AUTHENTICATION_MODE(1002, "认证模式不支持"),

    USERNAME_OR_PASSWORD_ERROR(1003, "用户名或密码错误"),

    NO_PERMISSION_ACCESS(1004, "无权限访问"),

    SYSTEM_ERROR(1005, "系统错误"),

    USERNAME_PASSWORD_ERROR(1006, "用户名或密码错误"),

    CREDENTIALS_EXPIRED(1008, "该账户的登录凭证已过期，请重新登录"),

    ACCOUNT_DISABLED(1009, "该账户已被禁用，请联系管理员"),

    ACCOUNT_LOCKED(1010, "该账号已被锁定，请联系管理员"),

    ACCOUNT_EXPIRED(1011, "账号已过期，请联系管理员"),

    PERMISSION_DENIED(1012, "没有访问权限，请联系管理员"),


    ARGUMENT_NOT_VALID_ERROR(1015, "参数校验异常"),


    // 对外接口异常枚举值开始
    OPEN_API_PARAM_CHECK_ERROR(1200, "请求参数校验异常"),

    OPEN_API_TIMEOUT_ERROR(1201, "服务超时，请重试"),

    REQUEST_METHOD_ERROR(1202, "请求方式错误"),

    REQUEST_PARAM_ERROR(1203, "请求参数格式错误"),

    SERVICE_INSIDE_ERROR(1204, "服务内部错误"),


    // 对外接口异常枚举值结束
    ;

    private Integer code;
    private String desc;
}
