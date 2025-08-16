package com.infuq.open.platform.common.exception;


import org.apache.commons.lang3.ObjectUtils;

import java.util.Objects;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Supplier;

/**
 * 临时
 *
 * @author infuq
 */
public class BusinessException extends RuntimeException {

    public BusinessException() {
        super();
    }

    public BusinessException(String message) {
        super(message);
    }

    public BusinessException(String message, Throwable cause) {
        super(message, cause);
    }

    public BusinessException(Throwable cause) {
        super(cause);
    }

    protected BusinessException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
        super(message, cause, enableSuppression, writableStackTrace);
    }

    /**
     *
     * @param i
     * @param message
     */
    public static void notZero(long i, String message) {
        isTrue(i != 0, message);
    }

    /**
     *
     * @param i
     * @param message
     */
    public static void isZero(long i, String message) {
        isTrue(i == 0, message);
    }

    /**
     *
     * @param object
     * @param message
     */
    public static void isNull(Object object, String message) {
        isTrue(object == null, message);
    }

    /**
     *
     * @param object
     * @param message
     */
    public static void notNull(Object object, String message) {
        isTrue(object != null, message);
    }

    /**
     *
     * @param object
     * @param message
     * @param consumer
     * @param t
     * @param <T>
     */
    public static <T> void notNull(Object object, String message, Consumer<T> consumer, T t) {
        isTrue(object != null, message, consumer, t);
    }

    /**
     *
     * @param object
     * @param message
     * @param consumer
     * @param t
     * @param u
     * @param <T>
     * @param <U>
     */
    public static <T, U> void notNull(Object object, String message, BiConsumer<T, U> consumer, T t, U u) {
        isTrue(object != null, message, consumer, t, u);
    }

    /**
     *
     * @param object
     * @param supplier
     */
    public static void notNull(Object object, Supplier<String> supplier) {
        if (Objects.isNull(object)) {
            throw new BusinessException(supplier.get());
        }
    }

    /**
     *
     * @param object
     * @param message
     */
    public static void isEmpty(Object object, String message) {
        isTrue(ObjectUtils.isEmpty(object), message);
    }

    /**
     *
     * @param object
     * @param message
     */
    public static void notEmpty(Object object, String message) {
        isTrue(!ObjectUtils.isEmpty(object), message);
    }

    /**
     *
     * @param expression
     * @param message
     */
    public static void isTrue(boolean expression, String message) {
        if (!expression) {
            throw new BusinessException(message);
        }
    }

    /**
     *
     * @param expression
     * @param supplier
     */
    public static void isTrue(boolean expression, Supplier<String> supplier) {
        if (!expression) {
            throw new BusinessException(supplier.get());
        }
    }

    /**
     *
     * @param expression
     * @param message
     * @param consumer
     * @param t
     * @param <T>
     */
    public static <T> void isTrue(boolean expression, String message, Consumer<T> consumer, T t) {
        if (!expression) {
            consumer.accept(t);
            throw new BusinessException(message);
        }
    }

    /**
     *
     * @param expression
     * @param message
     * @param consumer
     * @param t
     * @param u
     * @param <T>
     * @param <U>
     */
    public static <T, U> void isTrue(boolean expression, String message, BiConsumer<T, U> consumer, T t, U u) {
        if (!expression) {
            consumer.accept(t, u);
            throw new BusinessException(message);
        }
    }

    /**
     *
     * @param expression
     * @param message
     */
    public static void notTrue(boolean expression, String message) {
        if (expression) {
            throw new BusinessException(message);
        }
    }
}
