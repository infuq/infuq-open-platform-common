package com.infuq.open.platform.common.pojo;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


/**
 * 钉钉群助手消息对象
 *
 * @author infuq
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class DingtalkNoticeConfig {


    /**
     * url   https://oapi.dingtalk.com/robot/send
     */
    private String webhook;

    /**
     * access_token=9ed6b880ac8e2444420f4f128cce7eb52f56f8296ecb0d89fa2d799895e53dc2
     */
    private String token;


    /**
     * keyword = “推送”
     */
    private String keyword;


    /**
     * secret = SEC67eb0b211cd0044631129ebed5e81df3b5ccefff6ab5ee8603ed2b0523861374
     */
    private String secret;


    /**
     * timestamp
     */
    private Long timestamp;


}
