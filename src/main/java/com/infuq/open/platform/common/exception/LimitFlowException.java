package com.infuq.open.platform.common.exception;

/**
 * 限流异常
 *
 * @author infuq
 */
public class LimitFlowException extends RuntimeException {

    public LimitFlowException(String message) {
        super(message);
    }

    /**
     *
     * @param expression
     * @param message
     */
    public static void isTrue(boolean expression, String message) {
        if (!expression) {
            throw new LimitFlowException(message);
        }
    }

}
