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
public enum EnvEnum {

    LOCAL(0, "local", "本地环境"),
    DEV(1, "dev", "开发环境"),
    TEST(2, "test", "测试环境"),
    PRE(5, "pre", "预发环境"),
    PROD(7, "prod", "生产环境");

    private final Integer value;
    private final String shortName;
    private final String desc;

    /**
     *
     * @param shortName
     * @return 临时
     */
    public static EnvEnum findByShortName(String shortName) {
        if (StringUtils.isEmpty(shortName)) {
            return null;
        }
        return Arrays.stream(EnvEnum.values())
                .filter(type -> shortName.contains(type.getShortName())).findAny().orElse(null);
    }

}
