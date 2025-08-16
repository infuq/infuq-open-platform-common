package com.infuq.open.platform.common.dto;


import lombok.Data;

import javax.validation.constraints.NotBlank;

/**
 * ID统一请求体
 *
 * @author infuq
 */
@Data
public class IdReqDTO {

    /**
     * ID
     */
    @NotBlank(message = "id不能为空")
    private String id;
}
