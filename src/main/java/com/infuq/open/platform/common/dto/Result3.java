package com.infuq.open.platform.common.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.io.Serializable;

/**
 * 临时
 *
 * @author infuq
 */
@Data
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class Result3<T> implements Serializable {

    private T datas;
    private Integer resp_code;
    private String resp_msg;

}
