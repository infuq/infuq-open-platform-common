package com.infuq.open.platform.common.enums;


import com.infuq.open.platform.common.dto.GlobalSelectRspDTO;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * 接收状态
 *
 * @author infuq
 *
 */
@Getter
@AllArgsConstructor
public enum ReceiveStatusEnum {

    RECEIVE_SUCCESS(2, "创建成功"),
    DO_SUCCESS(3, "处理成功"),
    DO_FAIL(93, "处理失败"),
    NOT_NEED_HANDLE(95, "无需处理");

    private Integer id;
    private String desc;

    /**
     *
     * @param id
     * @return 临时
     */
    public static ReceiveStatusEnum findOne(Integer id) {
        return Arrays.stream(ReceiveStatusEnum.values())
                .filter(type -> type.getId().equals(id)).findAny().orElse(null);
    }

    /**
     *
     * @return 临时
     */
    public static List<GlobalSelectRspDTO> toList() {
        List<GlobalSelectRspDTO> list = new ArrayList<>();
        for (ReceiveStatusEnum e : ReceiveStatusEnum.values()) {
            list.add(GlobalSelectRspDTO.builder().dictValue(e.getId()).dictLabel(e.getDesc()).build());
        }
        return list;
    }
}
