package com.infuq.open.platform.common.util;

import cn.hutool.core.util.ObjectUtil;
import cn.hutool.json.JSONUtil;
import com.infuq.open.platform.common.constant.AuthConstant;
import com.infuq.open.platform.common.enums.ExceptionResultEnum;
import com.infuq.open.platform.common.exception.BusinessException;
import com.infuq.open.platform.common.pojo.UserInfo;
import com.nimbusds.jose.JWSObject;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import javax.servlet.http.HttpServletRequest;
import java.text.ParseException;

/**
 * 获取当前用户信息
 *
 * @author infuq
 */
@Slf4j
public class UserInfoUtil {

    /**
     * 获取当前登录用户信息
     *
     * @return 临时
     *
     */
    public static UserInfo getUserInfo() {
        HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();
        String token = request.getHeader(AuthConstant.JWT_TOKEN_HEADER);
        if (ObjectUtil.isEmpty(token)) {
            throw new BusinessException(ExceptionResultEnum.UNAUTHORIZED.getDesc());
        }
        String realToken = token.replace(AuthConstant.JWT_TOKEN_PREFIX, "");
        UserInfo userInfo = null;
        try {
            JWSObject jwsObject = JWSObject.parse(realToken);
            String payload = jwsObject.getPayload().toString();
            userInfo = JSONUtil.toBean(payload, UserInfo.class);
            if (userInfo.getExp() < System.currentTimeMillis() / 1000L) {
                throw new BusinessException(ExceptionResultEnum.TOKE_EXPIRED.getDesc());
            }
        } catch (ParseException e) {
            e.printStackTrace();
            log.error("解析用户token异常，token：{}，原因：{}", realToken, e.getMessage());
        }
        return userInfo;
    }

    /**
     * 获取用户用户ID
     *
     * @return 临时
     *
     */
    public static Long getUserId() {
        return getUserInfo().getUserId();
    }

    /**
     * 获取用户用户名称
     *
     * @return 临时
     *
     */
    public static String getUserName() {
        return getUserInfo().getUserName();
    }

    /**
     * 获取用户客户端ID
     *
     * @return 临时
     *
     */
    public static String getClientId() {
        return getUserInfo().getClientId();
    }
}
