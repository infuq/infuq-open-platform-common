package com.infuq.open.platform.common.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.apache.commons.lang3.StringUtils;

import java.util.Arrays;

/**
 * 临时
 *
 * @author infuq
 */
@Getter
@AllArgsConstructor
public enum OperationTypeEnum {

    ADD(1, "add", "添加"),
    UPDATE(2, "update", "更新");


    private final Integer value;
    private final String shortName;
    private final String desc;

    /**
     *
     * @param shortName
     * @return 临时
     */
    public static OperationTypeEnum findByShortName(String shortName) {
        if (StringUtils.isEmpty(shortName)) {
            return null;
        }
        return Arrays.stream(OperationTypeEnum.values())
                .filter(type -> shortName.contains(type.getShortName())).findAny().orElse(null);
    }

}
