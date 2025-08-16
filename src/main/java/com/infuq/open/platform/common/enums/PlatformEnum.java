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
public enum PlatformEnum {

    PPD("APP-00001", "拼拼订"),
    WMS3("APP-00002", "WMS3"),
    OMS3("APP-00006", "OMS3"),
    PPY("APP-00012", "拼拼云"),
    OPENPLATFORM("APP-00007", "开放平台"),

    // 三方
    SHUHAI("APP-00003", "蜀海"),
    WEITIAN("APP-00005", "伟添"),
    JUEPEI("APP-00008", "绝配"),
    CHANJET("APP-00009", "畅捷通"),
    YINBAO("APP-00010", "银豹"),
    KINGDEE("APP-00011", "金蝶云星空"),
    YONYOU("APP-00013", "用友"),
    SXH("APP-00014", "顺新晖"),
    QIMEN("APP-00015", "奇门"),
    ;

    private String code;
    private String desc;

    /**
     *
     * @param code
     * @return 临时
     */
    public static PlatformEnum findOne(String code) {
        return Arrays.stream(PlatformEnum.values())
                .filter(type -> type.getCode().equals(code)).findAny().orElse(null);
    }

}
