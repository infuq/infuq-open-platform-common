package com.infuq.open.platform.common.enums;

import com.infuq.open.platform.common.dto.GlobalSelectRspDTO;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * 推送状态
 *
 */
@Getter
@AllArgsConstructor
public enum PushStatusEnum {


    /**
     * 状态流转图
     *
     *            +--> 2
     *            |
     *  --> 1 ----+--> 95
     *            |
     *            +--> 92
     */

    CREATE_SUCCESS(1, "创建成功"),
    PUSH_SUCCESS(2, "推送成功"),
    PUSH_FAIL(92, "推送失败")
    ;

    private Integer id;
    private String desc;

    public static PushStatusEnum findOne(Integer id) {
        return Arrays.stream(PushStatusEnum.values()).filter(type -> type.getId().equals(id)).findAny().orElse(null);
    }

    public static List<GlobalSelectRspDTO> toList() {
        List<GlobalSelectRspDTO> list = new ArrayList<>();
        for (PushStatusEnum e : PushStatusEnum.values()) {
            list.add(GlobalSelectRspDTO.builder().dictValue(e.getId()).dictLabel(e.getDesc()).build());
        }
        return list;
    }
}
