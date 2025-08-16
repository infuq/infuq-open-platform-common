package com.infuq.open.platform.common.util;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.TypeReference;
import com.infuq.open.platform.common.dto.Result;
import com.infuq.open.platform.common.dto.Result2;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import okhttp3.*;
import org.apache.commons.lang3.StringUtils;

import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Map;

/**
 * 临时
 *
 * @author infuq
 */
@Slf4j
public class PostHttpHelper {


    /**
     *
     * @param data
     * @param url
     * @param respClazz
     * @param headerParams
     * @return 临时
     * @param <T>
     */
    public static <T> Result<List<T>> send(Object data, String url, Class<T> respClazz, Map<String, String> headerParams) {
        OkHttpClient client = new OkHttpClient().newBuilder().build();

        Request request = createRequest(data, url, headerParams);

        try {
            Response response = client.newCall(request).execute();
            assert response.body() != null;
            if (response.isSuccessful()) {
                String response_ = new String(response.body().bytes(), StandardCharsets.UTF_8);
                return JSONObject.parseObject(response_, new TypeReference<Result<List<T>>>(respClazz) {});
            } else {
                String response_ = new String(response.body().bytes(), StandardCharsets.UTF_8);
                InnerResult result_ = JSON.parseObject(response_, InnerResult.class);

                return Result.failed(result_.getError());
            }
        } catch (Exception e) {
            return Result.failed(e.getMessage());
        }
    }


    public static <T> Result<T> send2(Object data, String url, Class<T> respClazz, Map<String, String> headerParams) {
        OkHttpClient client = new OkHttpClient().newBuilder().build();

        Request request = createRequest(data, url, headerParams);

        try {
            Response response = client.newCall(request).execute();
            assert response.body() != null;
            if (response.isSuccessful()) {
                String response_ = new String(response.body().bytes(), StandardCharsets.UTF_8);
                log.info("调用返回内容:{}", response_);
                return JSONObject.parseObject(response_, new TypeReference<Result<T>>(respClazz) {});
            } else {
                String response_ = new String(response.body().bytes(), StandardCharsets.UTF_8);
                log.error("调用返回内容:{}", response_);
                InnerResult result_ = JSON.parseObject(response_, InnerResult.class);

                return Result.failed(result_.getError());
            }
        } catch (Exception e) {
            log.error("调用请求异常,message:{}", e.getMessage(), e);
            return Result.failed(e.getMessage());
        }
    }

    /**
     *
     * @param data
     * @param url
     * @param respClazz
     * @param headerParams
     * @return 临时
     * @param <T>
     */
    public static <T> Result2<T> send3(Object data, String url, Class<T> respClazz, Map<String, String> headerParams) {
        OkHttpClient client = new OkHttpClient().newBuilder().build();

        Request request = createRequest(data, url, headerParams);

        try {
            Response response = client.newCall(request).execute();
            assert response.body() != null;
            if (response.isSuccessful()) {
                String response_ = new String(response.body().bytes(), StandardCharsets.UTF_8);
                log.info("调用返回内容:{}", response_);
                return JSONObject.parseObject(response_, new TypeReference<Result2<T>>(respClazz) {});
            } else {
                String response_ = new String(response.body().bytes(), StandardCharsets.UTF_8);
                log.error("调用返回内容:{}", response_);
                InnerResult result_ = JSON.parseObject(response_, InnerResult.class);

                return Result2.failed(result_.getError());
            }
        } catch (Exception e) {
            log.error("调用请求异常,message:{}", e.getMessage(), e);
            return Result2.failed(e.getMessage());
        }
    }

    /**
     *
     * @param data
     * @param url
     * @param headerParams
     * @return 临时
     */
    private static Request createRequest(Object data, String url, Map<String, String> headerParams) {
        MediaType mediaType = MediaType.parse("application/json");
        RequestBody body = RequestBody.create(mediaType, JSON.toJSONString(data));

        Headers headers = setHeaderParams(headerParams);

        log.info("调用接口地址:{},头部参数:{},请求参数:{}", url, JSON.toJSONString(headers), JSON.toJSONString(data));

        return new Request.Builder()
                .url(url)
                .method("POST", body)
                .addHeader("Content-Type", "application/json")
                .headers(headers)
                .build();
    }


    /**
     *
     * @param headerParams
     * @return 临时
     */
    static Headers setHeaderParams(Map<String, String> headerParams) {
        Headers headers;
        Headers.Builder headersbuilder = new Headers.Builder();
        if (headerParams != null && headerParams.size() > 0) {
            for (String key : headerParams.keySet()) {
                if (StringUtils.isNotEmpty(key) && StringUtils.isNotEmpty(headerParams.get(key))) {
                    headersbuilder.add(key, headerParams.get(key));
                }
            }
        }

        headers = headersbuilder.build();
        return headers;
    }


    @Data
    private static class InnerResult {
        private Integer status;
        private String error;
    }




}
