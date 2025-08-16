package com.infuq.open.platform.common.enums;

import java.util.Arrays;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 临时
 *
 * @author infuq
 */
@Getter
@AllArgsConstructor
public enum DeleteEnum {
    NOT_DELETE(0, "未删除"),
    DELETE(1, "已删除");

    private Integer id;
    private String desc;

    /**
     *
     * @param id
     * @return 临时
     */
    public static DeleteEnum findOne(Integer id) {
        return Arrays.stream(DeleteEnum.values())
                .filter(type -> type.getId().equals(id)).findAny().orElse(null);
    }
}