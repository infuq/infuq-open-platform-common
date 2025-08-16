package com.infuq.open.platform.common.dto;

import lombok.Data;
import javax.validation.constraints.NotNull;

@Data
public class Code {

    /**
     * 编号
     */
    @NotNull
    private String code;
}
