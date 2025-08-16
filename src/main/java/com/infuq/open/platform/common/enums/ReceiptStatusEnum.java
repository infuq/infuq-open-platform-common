package com.infuq.open.platform.common.enums;


import com.infuq.open.platform.common.dto.GlobalSelectRspDTO;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * 回执状态
 *
 */
@Getter
@AllArgsConstructor
public enum ReceiptStatusEnum {

    /**
     * 状态流转图
     *
     *     +--> 1
     *     |
     *  ---+          +--> 3
     *     |          |
     *     +--> 2 ----+
     *                |
     *                +--> 4
     */

    NO_RECEIPT(1, "无需回执"),
    WAIT_RECEIPT(2, "等待回执"),
    RECEIPT_SUCCESS(3, "回执成功"),
    RECEIPT_FAIL(4, "回执失败"),
    ;

    private Integer id;
    private String desc;

    public static ReceiptStatusEnum findOne(Integer id) {
        return Arrays.stream(ReceiptStatusEnum.values())
                .filter(type -> type.getId().equals(id)).findAny().orElse(null);
    }

    public static List<GlobalSelectRspDTO> toList() {
        List<GlobalSelectRspDTO> list = new ArrayList<>();
        for (ReceiptStatusEnum e : ReceiptStatusEnum.values()) {
            list.add(GlobalSelectRspDTO.builder().dictValue(e.getId()).dictLabel(e.getDesc()).build());
        }
        return list;
    }
}
