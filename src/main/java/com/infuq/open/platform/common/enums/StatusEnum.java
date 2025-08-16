package com.infuq.open.platform.common.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;

/**
 * 删状态枚举值
 *
 * @author infuq
 */
@Getter
@AllArgsConstructor
public enum StatusEnum {
    NOT_ENABLE(0, "禁用"),
    ENABLE(1, "启用");

    private Integer id;
    private String desc;

    /**
     *
     * @param id
     * @return 临时
     */
    public static StatusEnum findOne(Integer id) {
        return Arrays.stream(StatusEnum.values())
                .filter(type -> type.getId().equals(id)).findAny().orElse(null);
    }
}
