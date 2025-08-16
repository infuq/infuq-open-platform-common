package com.infuq.open.platform.common.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;
import java.util.Objects;

@Getter
@AllArgsConstructor
public enum DingtalkMsgTypeEnum {

    TEXT("text"), LINK("link"), MARKDOWN("markdown"), ACTIONCARD("actionCard"), FEEDCARD("feedCard");

    private String value;


    public static DingtalkMsgTypeEnum findOne(String value) {
        return Arrays.stream(DingtalkMsgTypeEnum.values())
                .filter(type -> Objects.equals(type.getValue(), value)).findAny().orElse(null);
    }
}
