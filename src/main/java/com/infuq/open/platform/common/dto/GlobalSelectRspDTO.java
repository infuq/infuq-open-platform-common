package com.infuq.open.platform.common.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 全局下拉框返回(带类型)
 *
 * @author infuq
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class GlobalSelectRspDTO {

    /**
     * 编号
     */
    private Object dictValue;

    /**
     * 名称
     */
    private String dictLabel;

    /**
     * 类型
     */
    private Object dictType;

    /**
     * 排序
     */
    private int order;
}
