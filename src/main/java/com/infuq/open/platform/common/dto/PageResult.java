package com.infuq.open.platform.common.dto;

import lombok.Data;

import java.util.Collections;
import java.util.List;

/**
 * 临时
 *
 * @author infuq
 */
@Data
public class PageResult<T> extends Result<List<T>> {

    /**
     * 页码
     */
    private Long pageNo = 1L;
    /**
     * 每页记录数
     */
    private Long pageSize = 20L;
    /**
     * 总数
     */
    private Long total = 0L;

    public PageResult(List<T> data, int resp_code, String resp_msg,
                      Long pageNo, Long pageSize, Long total) {
        super(data, resp_code, resp_msg);
        this.pageNo = pageNo;
        this.pageSize = pageSize;
        this.total = total;
    }

    public static <T> PageResult<T> success(List<T> data, Long pageNo, Long pageSize, Long total) {
        return new PageResult<>(data, DEFAULT_SUCCESS_CODE, DEFAULT_SUCCESS_MESSAGE, pageNo, pageSize, total);
    }

    public static <A> PageResult<A> success(List<A> data, Long total) {
        return success(data, null, null, total);
    }

    public static <A> PageResult<A> ofEmpty() {
        return success(Collections.emptyList(), 0L);
    }

    public PageResult() {
    }
}
