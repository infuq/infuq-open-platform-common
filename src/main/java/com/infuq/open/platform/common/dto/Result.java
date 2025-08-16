package com.infuq.open.platform.common.dto;

import cn.hutool.core.util.IdUtil;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 临时
 *
 * @author infuq
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Result<T> {

    public static final int DEFAULT_SUCCESS_CODE = 200;
    public static final int DEFAULT_FAIL_CODE = 400;
    public static final String DEFAULT_SUCCESS_MESSAGE = "成功";

    /**
     * 接口请求ID
     */
    protected String requestId;
    /**
     * 接口数据
     */
    protected T data;
    /**
     * 接口编码
     */
    protected int code;
    /**
     * 接口消息
     */
    protected String message;
    /**
     * 原始数据
     */
    protected String rawData;



    public Result(T data, int code, String message) {
        this.requestId = reqId();
        this.data = data;
        this.code = code;
        this.message = message;
    }

    public Result(String requestId, T data, int code, String message) {
        this.requestId = requestId;
        this.data = data;
        this.code = code;
        this.message = message;
    }


    public static <T> Result<T> succeed(T data) {
        return new Result<>(reqId(), data, DEFAULT_SUCCESS_CODE, null);
    }

    public static <T> Result<T> succeed(T data, String message) {
        return new Result<>(reqId(), data, DEFAULT_SUCCESS_CODE, message);
    }

    public static <T> Result<T> succeed(String message) {
        return new Result<>(reqId(), null, DEFAULT_SUCCESS_CODE, message);
    }

    public static <T> Result<T> failed(String message) {
        return new Result<>(reqId(), null, DEFAULT_FAIL_CODE, message);
    }

    public static <T> Result<T> failed(T data, String message) {
        return new Result<>(reqId(), data, DEFAULT_FAIL_CODE, message);
    }

    public static <T> Result<T> failed(T data, String message, String rawData) {
        return new Result<>(reqId(), data, DEFAULT_FAIL_CODE, message, rawData);
    }

    public static <T> Result<T> failed(int code, String message) {
        return new Result<>(reqId(), null, code, message);
    }

    public static <T> Result<T> failed(T data, int code, String message) {
        return new Result<>(reqId(), data, code, message);
    }

    private static String reqId() {
        return IdUtil.fastSimpleUUID();
    }

    public boolean success() {
        return DEFAULT_SUCCESS_CODE == this.code;
    }


}
