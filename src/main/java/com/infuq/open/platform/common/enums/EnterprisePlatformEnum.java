package com.infuq.open.platform.common.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;

/**
 * 临时
 *
 * @author infuq
 */
@Getter
@AllArgsConstructor
public enum EnterprisePlatformEnum {

    OMS(1, "OMS"),
    WMS(2, "WMS")
    ;

    private Integer id;
    private String desc;

    /**
     *
     * @param id
     * @return 临时
     */
    public static EnterprisePlatformEnum findOne(Integer id) {
        return Arrays.stream(EnterprisePlatformEnum.values())
                .filter(type -> type.getId().equals(id)).findAny().orElse(null);
    }

}
