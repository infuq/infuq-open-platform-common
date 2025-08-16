package com.infuq.open.platform.common.dto;

import cn.hutool.core.util.IdUtil;
import lombok.Data;

/**
 * 开放API数据接口返回类
 *
 * @author infuq
 *
 */
@Data
public class OpenResult<T> {

    /**
     * 成功编码
     */
    public static final int DEFAULT_SUCCESS_CODE = 200;

    /**
     * 服务异常编码
     */
    public static final int DEFAULT_FAIL_CODE = 500;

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
    protected String message = "";

    public OpenResult() {
    }

    public OpenResult(T data, int code, String message) {
        this.requestId = reqId();
        this.data = data;
        this.code = code;
        this.message = message;
    }

    public OpenResult(int code, String message) {
        this.requestId = reqId();
        this.code = code;
        this.message = message;
    }

    public static <T> OpenResult<T> success(T data) {
        return new OpenResult<>(data, DEFAULT_SUCCESS_CODE, null);
    }


    public static <T> OpenResult<T> fail(String message) {
        return new OpenResult<>(DEFAULT_FAIL_CODE, message);
    }


    public static <T> OpenResult<T> fail(int code, String message) {
        return new OpenResult<>(code, message);
    }

    private static String reqId() {
        return IdUtil.fastSimpleUUID();
    }

}
