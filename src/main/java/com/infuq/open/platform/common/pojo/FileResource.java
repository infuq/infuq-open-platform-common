package com.infuq.open.platform.common.pojo;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 临时
 *
 * @author infuq
 */
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Data
public class FileResource {

    private String name;

    private byte[] bytes;
}
