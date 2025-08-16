package com.infuq.open.platform.common.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Result_ {

    private Integer resp_code;
    private String resp_msg;
    public boolean success() {
        return 200 == this.resp_code;
    }

}
