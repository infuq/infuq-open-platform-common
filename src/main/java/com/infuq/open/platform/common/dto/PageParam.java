package com.infuq.open.platform.common.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 分页参数
 *
 * @author infuq
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class PageParam {

    /**
     * 当前分页
     */
    private Integer pageNo = 1;

    /**
     * 分页数
     */
    private Integer pageSize = 20;
}
