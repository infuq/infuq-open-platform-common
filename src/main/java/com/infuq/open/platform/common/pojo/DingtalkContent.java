package com.infuq.open.platform.common.pojo;

import lombok.Data;

/**
 * 临时
 *
 * @author infuq
 */
@Data
public abstract class DingtalkContent {

    /**
     * 消息类型
     */
    private String msgtype;

    /**
     * 消息头
     */
    private String title;

    /**
     * 消息内容
     */
    private String text;
}
