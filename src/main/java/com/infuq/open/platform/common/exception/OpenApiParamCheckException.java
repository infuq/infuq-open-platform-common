package com.infuq.open.platform.common.exception;

import org.apache.commons.lang3.ObjectUtils;

/**
 * 开放接口参数校验异常
 *
 */
public class OpenApiParamCheckException extends RuntimeException {


    public OpenApiParamCheckException(String message) {
        super(message);
    }


    /**
     * 断言为true false抛出异常
     *
     * @param expression
     * @param message    异常消息
     */
    public static void isTrue(boolean expression, String message) {
        if (!expression) {
            throw new OpenApiParamCheckException(message);
        }
    }


    /**
     * 断言集合不为空 为空抛出异常
     *
     * @param object
     * @param message 异常消息
     */
    public static void notEmpty(Object object, String message) {
        isTrue(!ObjectUtils.isEmpty(object), message);
    }
}
