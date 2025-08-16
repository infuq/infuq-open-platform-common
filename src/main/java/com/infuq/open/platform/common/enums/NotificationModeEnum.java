package com.infuq.open.platform.common.enums;

import com.infuq.open.platform.common.dto.GlobalSelectRspDTO;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

/**
 * 应用通知方式枚举
 *
 * @author infuq
 *
 */
@Getter
@AllArgsConstructor
public enum NotificationModeEnum {

    DING_TALK(1, "钉钉"),
    QY_WECHAT(2, "企业微信");

    private final Integer value;
    private final String desc;

    /**
     *
     * @param value
     * @return 临时
     */
    public static NotificationModeEnum findOne(Integer value) {
        return Arrays.stream(NotificationModeEnum.values())
                .filter(type -> Objects.equals(type.getValue(), value)).findAny().orElse(null);
    }

    /**
     *
     * @return 临时
     */
    public static List<GlobalSelectRspDTO> toList() {
        List<GlobalSelectRspDTO> list = new ArrayList<>();
        for (NotificationModeEnum e : NotificationModeEnum.values()) {
            list.add(GlobalSelectRspDTO.builder().dictValue(e.getValue()).dictLabel(e.getDesc()).build());
        }
        return list;
    }
}
