package com.infuq.open.platform.common.exception;


import org.apache.commons.lang3.ObjectUtils;

import java.util.Objects;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Supplier;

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
     * 断言不为0 为0抛出异常
     *
     */
    public static void notZero(long i, String message) {
        isTrue(i != 0, message);
    }

    /**
     * 断言为0 不为0抛出异常
     *
     */
    public static void isZero(long i, String message) {
        isTrue(i == 0, message);
    }

    /**
     * 断言为null 不为null抛出异常
     *
     */
    public static void isNull(Object object, String message) {
        isTrue(object == null, message);
    }

    /**
     * 断言不为null 为null抛出异常
     *
     */
    public static void notNull(Object object, String message) {
        isTrue(object != null, message);
    }

    /**
     * 断言不为null 不为null抛出异常
     *
     * @param object
     * @param message  异常消息
     * @param consumer 抛出异常前的消息处理
     * @param t
     * @param
     */
    public static <T> void notNull(Object object, String message, Consumer<T> consumer, T t) {
        isTrue(object != null, message, consumer, t);
    }

    /**
     * 断言不为null 不为null抛出异常
     *
     * @param object
     * @param message  异常消息
     * @param consumer 抛出异常前的消息处理
     * @param t
     * @param u
     * @param <T>
     * @param <U>
     */
    public static <T, U> void notNull(Object object, String message, BiConsumer<T, U> consumer, T t, U u) {
        isTrue(object != null, message, consumer, t, u);
    }

    /**
     * 断言为true false抛出异常
     *
     * @param object
     * @param supplier   异常提示
     */
    public static void notNull(Object object, Supplier<String> supplier) {
        if (Objects.isNull(object)) {
            throw new BusinessException(supplier.get());
        }
    }

    /**
     * 断言集合为空 不为空抛出异常
     *
     * @param object
     * @param message 异常消息
     */
    public static void isEmpty(Object object, String message) {
        isTrue(ObjectUtils.isEmpty(object), message);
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

    /**
     * 断言为true false抛出异常
     *
     * @param expression
     * @param message    异常消息
     */
    public static void isTrue(boolean expression, String message) {
        if (!expression) {
            throw new BusinessException(message);
        }
    }

    /**
     * 断言为true false抛出异常
     *
     * @param expression
     * @param supplier   异常提示
     */
    public static void isTrue(boolean expression, Supplier<String> supplier) {
        if (!expression) {
            throw new BusinessException(supplier.get());
        }
    }

    /**
     * 断言为true false抛出异常
     *
     * @param expression
     * @param message    异常消息
     * @param consumer   抛出异常前的消息处理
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
     * 断言为true false抛出异常
     *
     * @param expression
     * @param message    异常消息
     * @param consumer   抛出异常前的消息处理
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
     * 断言为false true抛出异常
     *
     * @param expression
     * @param message    异常消息
     */
    public static void notTrue(boolean expression, String message) {
        if (expression) {
            throw new BusinessException(message);
        }
    }
}
