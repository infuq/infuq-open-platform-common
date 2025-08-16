package com.infuq.open.platform.common.constant;

import cn.hutool.core.net.NetUtil;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

import java.time.format.DateTimeFormatter;

/**
 * 临时
 *
 * @author infuq
 */
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class GlobalConstant {

    /**
     * 起始时间为2020-09-01 00:00:00 最多到达时间2090-05-08 15:47:35
     */
    public static final long START_TIMESTAMP = 1_598_889_600_000L;

    /**
     * 默认日期时间格式
     */
    public static final String DEFAULT_DATE_TIME_FORMAT = "yyyy-MM-dd HH:mm:ss";

    public static final DateTimeFormatter DEFAULT_DATE_TIME_FORMATTER = DateTimeFormatter.ofPattern(
            DEFAULT_DATE_TIME_FORMAT);

    /**
     * 默认日期格式
     */
    public static final String DEFAULT_DATE_FORMAT = "yyyy-MM-dd";

    public static final DateTimeFormatter DEFAULT_DATE_FORMATTER = DateTimeFormatter.ofPattern(DEFAULT_DATE_FORMAT);

    /**
     * 数字日期格式
     */
    public static final String NUMBER_DATE_FORMAT = "yyMMdd";

    public static final DateTimeFormatter NUMBER_DATE_FORMATTER = DateTimeFormatter.ofPattern(NUMBER_DATE_FORMAT);

    /**
     * 默认时间格式
     */
    public static final String DEFAULT_TIME_FORMAT = "HH:mm:ss";

    public static final DateTimeFormatter DEFAULT_TIME_FORMATTER = DateTimeFormatter.ofPattern(DEFAULT_TIME_FORMAT);

    public static final String ID = "id";
    public static final String CODE = "code";
    public static final String COLON = ":";
    public static final String REQUEST = "request";
    public static final String CODE_COLON = CODE + COLON;
    public static final String REQUEST_COLON = REQUEST + COLON;


    //隔离环境字段
    public static final String ISOLATION_ENVIRONMENT_FIELD = "isolation_environment";
    public static final String ISOLATION_ENVIRONMENT_PROPERTY = "isolationEnvironment";

    public static final Integer ZERO = 0;
    public static final Integer ONE = 1;


    public static final String LOCALHOST = NetUtil.getLocalhostStr();
    public static final String ID_COLON = ID + COLON;

    public static final String DEV = "dev";
    public static final String DEV_SERVER = "172.17.0";

}
