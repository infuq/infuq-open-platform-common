package com.infuq.open.platform.common.dto;

import cn.hutool.core.util.IdUtil;
import lombok.AllArgsConstructor;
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
public class Result2<T> {


    public static final int DEFAULT_SUCCESS_CODE = 200;
    public static final int DEFAULT_FAIL_CODE = 400;
    public static final String DEFAULT_SUCCESS_MESSAGE = "成功";

    /**
     * 接口请求ID
     */
    protected String requestId;

    private T data;

    private Integer status;

    private String message;

    public boolean success() {
        return 200 == this.status;
    }

    public static <T> Result2<T> failed(String message) {
        return new Result2<>(reqId(), null, DEFAULT_FAIL_CODE, message);
    }

    private static String reqId() {
        return IdUtil.fastSimpleUUID();
    }

}
