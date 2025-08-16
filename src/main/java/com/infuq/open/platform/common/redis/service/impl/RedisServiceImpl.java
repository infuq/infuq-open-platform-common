package com.infuq.open.platform.common.redis.service.impl;

import cn.hutool.core.util.ObjectUtil;
import com.infuq.open.platform.common.redis.service.RedisService;
import org.springframework.data.redis.core.RedisTemplate;

import javax.annotation.Resource;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;

/**
 * 临时
 *
 * @author infuq
 */
public class RedisServiceImpl implements RedisService {

    /**
     * 默认过期时间（3小时）
     */
    private final static long DEFAULT_EXPIRE_TIME = 60 * 60 * 3;

    @Resource
    private RedisTemplate<String, Object> redisTemplate;

    /**
     *
     * @param key
     * @param value
     * @param time
     */
    @Override
    public void set(String key, Object value, long time) {
        redisTemplate.opsForValue().set(key, value, time, TimeUnit.SECONDS);
    }

    /**
     *
     * @param key
     * @param value
     */
    @Override
    public void set(String key, Object value) {
        redisTemplate.opsForValue().set(key, value);
    }

    /**
     *
     * @param key
     * @return 临时
     */
    @Override
    public String get(String key) {
        Object obj = redisTemplate.opsForValue().get(key);
        return ObjectUtil.isNotEmpty(obj) ? obj.toString() : null;
    }

    /**
     *
     * @param key
     * @return 临时
     */
    @Override
    public Boolean del(String key) {
        return redisTemplate.delete(key);
    }

    /**
     *
     * @param keys
     * @return 临时
     */
    @Override
    public Long del(List<String> keys) {
        return redisTemplate.delete(keys);
    }

    /**
     *
     * @param key
     * @param time
     * @return 临时
     */
    @Override
    public Boolean expire(String key, long time) {
        return redisTemplate.expire(key, time, TimeUnit.SECONDS);
    }

    /**
     *
     * @param key
     * @return 临时
     */
    @Override
    public Long getExpire(String key) {
        return redisTemplate.getExpire(key, TimeUnit.SECONDS);
    }

    /**
     *
     * @param key
     * @return 临时
     */
    @Override
    public Boolean hasKey(String key) {
        return redisTemplate.hasKey(key);
    }

    /**
     *
     * @param key
     * @param delta
     * @return 临时
     */
    @Override
    public Long incr(String key, long delta) {
        return redisTemplate.opsForValue().increment(key, delta);
    }

    /**
     *
     * @param key
     * @param delta
     * @return 临时
     */
    @Override
    public Long decr(String key, long delta) {
        return redisTemplate.opsForValue().increment(key, -delta);
    }

    /**
     *
     * @param key
     * @param hashKey
     * @return 临时
     */
    @Override
    public Object hGet(String key, String hashKey) {
        return redisTemplate.opsForHash().get(key, hashKey);
    }

    /**
     *
     * @param key
     * @param hashKey
     * @param value
     * @param time
     * @return 临时
     */
    @Override
    public Boolean hSet(String key, String hashKey, Object value, long time) {
        redisTemplate.opsForHash().put(key, hashKey, value);
        return expire(key, time);
    }

    /**
     *
     * @param key
     * @param hashKey
     * @param value
     */
    @Override
    public void hSet(String key, String hashKey, Object value) {
        redisTemplate.opsForHash().put(key, hashKey, value);
    }

    /**
     *
     * @param key
     * @return 临时
     */
    @Override
    public Map<Object, Object> hGetAll(String key) {
        return redisTemplate.opsForHash().entries(key);
    }

    /**
     *
     * @param key
     * @param map
     * @param time
     * @return 临时
     */
    @Override
    public Boolean hSetAll(String key, Map<String, Object> map, long time) {
        redisTemplate.opsForHash().putAll(key, map);
        return expire(key, time);
    }

    /**
     *
     * @param key
     * @param map
     */
    @Override
    public void hSetAll(String key, Map<String, ?> map) {
        redisTemplate.opsForHash().putAll(key, map);
    }

    /**
     *
     * @param key
     * @param hashKey
     */
    @Override
    public void hDel(String key, Object... hashKey) {
        redisTemplate.opsForHash().delete(key, hashKey);
    }

    /**
     *
     * @param key
     * @param hashKey
     * @return 临时
     */
    @Override
    public Boolean hHasKey(String key, String hashKey) {
        return redisTemplate.opsForHash().hasKey(key, hashKey);
    }

    /**
     *
     * @param key
     * @param hashKey
     * @param delta
     * @return 临时
     */
    @Override
    public Long hIncr(String key, String hashKey, Long delta) {
        return redisTemplate.opsForHash().increment(key, hashKey, delta);
    }

    /**
     *
     * @param key
     * @param hashKey
     * @param delta
     * @return 临时
     */
    @Override
    public Long hDecr(String key, String hashKey, Long delta) {
        return redisTemplate.opsForHash().increment(key, hashKey, -delta);
    }

    /**
     *
     * @param key
     * @return 临时
     */
    @Override
    public Set<Object> sMembers(String key) {
        return redisTemplate.opsForSet().members(key);
    }

    /**
     *
     * @param key
     * @param values
     * @return 临时
     */
    @Override
    public Long sAdd(String key, Object... values) {
        return redisTemplate.opsForSet().add(key, values);
    }

    /**
     *
     * @param key
     * @param time
     * @param values
     * @return 临时
     */
    @Override
    public Long sAdd(String key, long time, Object... values) {
        Long count = redisTemplate.opsForSet().add(key, values);
        expire(key, time);
        return count;
    }

    /**
     *
     * @param key
     * @param value
     * @return 临时
     */
    @Override
    public Boolean sIsMember(String key, Object value) {
        return redisTemplate.opsForSet().isMember(key, value);
    }

    /**
     *
     * @param key
     * @return 临时
     */
    @Override
    public Long sSize(String key) {
        return redisTemplate.opsForSet().size(key);
    }

    /**
     *
     * @param key
     * @param values
     * @return 临时
     */
    @Override
    public Long sRemove(String key, Object... values) {
        return redisTemplate.opsForSet().remove(key, values);
    }

    /**
     *
     * @param key
     * @param start
     * @param end
     * @return 临时
     */
    @Override
    public List<Object> lRange(String key, long start, long end) {
        return redisTemplate.opsForList().range(key, start, end);
    }

    /**
     *
     * @param key
     * @return 临时
     */
    @Override
    public Long lSize(String key) {
        return redisTemplate.opsForList().size(key);
    }

    /**
     *
     * @param key
     * @param index
     * @return 临时
     */
    @Override
    public Object lIndex(String key, long index) {
        return redisTemplate.opsForList().index(key, index);
    }

    /**
     *
     * @param key
     * @param value
     * @return 临时
     */
    @Override
    public Long lPush(String key, Object value) {
        return redisTemplate.opsForList().rightPush(key, value);
    }

    /**
     *
     * @param key
     * @param value
     * @param time
     * @return 临时
     */
    @Override
    public Long lPush(String key, Object value, long time) {
        Long index = redisTemplate.opsForList().rightPush(key, value);
        expire(key, time);
        return index;
    }


    /**
     *
     * @param key
     * @param values
     * @return 临时
     */
    @Override
    public Long lPushAll(String key, Object... values) {
        return redisTemplate.opsForList().rightPushAll(key, values);
    }

    /**
     *
     * @param key
     * @param time
     * @param values
     * @return 临时
     */
    @Override
    public Long lPushAll(String key, Long time, Object... values) {
        Long count = redisTemplate.opsForList().rightPushAll(key, values);
        expire(key, time);
        return count;
    }

    /**
     *
     * @param key
     * @param count
     * @param value
     * @return 临时
     */
    @Override
    public Long lRemove(String key, long count, Object value) {
        return redisTemplate.opsForList().remove(key, count, value);
    }


}
