package com.infuq.open.platform.common.exception;

import org.apache.commons.lang3.ObjectUtils;

/**
 * 开放接口参数校验异常
 *
 * @author infuq
 *
 */
public class OpenApiParamCheckException extends RuntimeException {


    public OpenApiParamCheckException(String message) {
        super(message);
    }

    /**
     *
     * @param expression
     * @param message
     */
    public static void isTrue(boolean expression, String message) {
        if (!expression) {
            throw new OpenApiParamCheckException(message);
        }
    }

    /**
     *
     * @param object
     * @param message
     */
    public static void notEmpty(Object object, String message) {
        isTrue(!ObjectUtils.isEmpty(object), message);
    }


}
