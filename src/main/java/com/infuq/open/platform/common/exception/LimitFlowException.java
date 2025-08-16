package com.infuq.open.platform.common.exception;

/**
 * 限流异常
 */
public class LimitFlowException extends RuntimeException {

    public LimitFlowException(String message) {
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
            throw new LimitFlowException(message);
        }
    }

}
