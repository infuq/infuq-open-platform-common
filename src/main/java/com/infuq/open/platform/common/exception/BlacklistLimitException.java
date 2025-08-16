package com.infuq.open.platform.common.exception;

import org.apache.commons.lang3.ObjectUtils;

/**
 * 临时
 *
 * @author infuq
 */
public class BlacklistLimitException extends RuntimeException {

    public BlacklistLimitException(String message) {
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
