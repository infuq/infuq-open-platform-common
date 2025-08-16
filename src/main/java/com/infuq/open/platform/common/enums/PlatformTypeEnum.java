package com.infuq.open.platform.common.enums;

import com.infuq.open.platform.common.dto.GlobalSelectRspDTO;
import lombok.AllArgsConstructor;
import lombok.Getter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * 临时
 *
 * @author infuq
 */
@Getter
@AllArgsConstructor
public enum PlatformTypeEnum {

    PLATFORM_OMS(1, "OMS"),
    PLATFORM_WMS(2, "WMS");

    private Integer id;
    private String desc;

    /**
     *
     * @param id
     * @return 临时
     */
    public static PlatformTypeEnum findOne(Integer id) {
        return Arrays.stream(PlatformTypeEnum.values()).filter(type -> type.getId().equals(id)).findAny().orElse(null);
    }

    /**
     *
     * @return 临时
     */
    public static List<GlobalSelectRspDTO> toList() {
        List<GlobalSelectRspDTO> list = new ArrayList<>();
        for (PlatformTypeEnum e : PlatformTypeEnum.values()) {
            list.add(GlobalSelectRspDTO.builder().dictValue(e.getId()).dictLabel(e.getDesc()).build());
        }
        return list;
    }
}
