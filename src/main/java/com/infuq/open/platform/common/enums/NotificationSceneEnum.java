package com.infuq.open.platform.common.enums;

import com.infuq.open.platform.common.dto.GlobalSelectRspDTO;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

/**
 * 应用通知场景枚举
 *
 * @author infuq
 *
 */
@Getter
@AllArgsConstructor
public enum NotificationSceneEnum {

    PUSH_FAIL(1, "推送失败"),
    HANDLE_FAIL(2, "处理失败"),
    DISPATCH_FAIL(3, "调度失败"),
    DISPATCH_EXECUTE_FAIL(4, "调度执行失败");

    private final Integer value;
    private final String desc;

    /**
     *
     * @param value
     * @return 临时
     */
    public static NotificationSceneEnum findOne(Integer value) {
        return Arrays.stream(NotificationSceneEnum.values())
                .filter(type -> Objects.equals(type.getValue(), value)).findAny().orElse(null);
    }

    /**
     *
     * @return 临时
     */
    public static List<GlobalSelectRspDTO> toList() {
        List<GlobalSelectRspDTO> list = new ArrayList<>();
        for (NotificationSceneEnum e : NotificationSceneEnum.values()) {
            list.add(GlobalSelectRspDTO.builder().dictValue(e.getValue()).dictLabel(e.getDesc()).build());
        }
        return list;
    }
}
