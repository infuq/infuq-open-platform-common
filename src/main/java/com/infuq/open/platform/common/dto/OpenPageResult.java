package com.infuq.open.platform.common.dto;

import cn.hutool.core.util.IdUtil;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;

import java.util.List;

/**
 * 开放API数据接口分页返回类
 *
 * @author infuq
 *
 */
@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class OpenPageResult<T> {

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
    protected List<T> data;

    /**
     * 接口编码
     */
    protected int code;

    /**
     * 接口消息
     */
    protected String message;

    /**
     * 条数
     */
    private Long total;

    public OpenPageResult() {

    }

    public OpenPageResult(List<T> data, Long total, int code, String message) {
        this.requestId = reqId();
        this.data = data;
        this.total = total;
        this.code = code;
        this.message = message;
    }

    public OpenPageResult(List<T> data, Long total, int code) {
        this.requestId = reqId();
        this.data = data;
        this.total = total;
        this.code = code;
    }

    public OpenPageResult(int code, String message) {
        this.requestId = reqId();
        this.code = code;
        this.message = message;
    }

    public static <T> OpenPageResult<T> success(List<T> data, Long total, int code, String message) {
        return new OpenPageResult(data, total, code, message);
    }

    public static <T> OpenPageResult<T> success(List<T> data, Long total, int code) {
        return new OpenPageResult(data, total, code);
    }

    public static <T> OpenPageResult<T> fail(int code, String message) {
        return new OpenPageResult(code, message);
    }

    private static String reqId() {
        return IdUtil.fastSimpleUUID();
    }
}
