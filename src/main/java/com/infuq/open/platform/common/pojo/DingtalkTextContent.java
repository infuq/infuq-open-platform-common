package com.infuq.open.platform.common.pojo;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * 临时
 *
 * @author infuq
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class DingtalkTextContent extends DingtalkContent {

    /**
     * text 内容
     */
    private String content;

    /**
     * 手机号
     */
    private List<String> atMobiles;


    private List<String> atUserIds;

    /**
     * 是否@所有人
     */
    private boolean isAtAll;
}
