package com.zhishu.autonomy.lock.impl;

import com.zhishu.autonomy.lock.DistributedLockService;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.data.redis.core.script.DefaultRedisScript;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Arrays;
import java.util.UUID;

@Service
@Slf4j
public class DistributedLockServiceImpl implements DistributedLockService {

    private static final ThreadLocal<String> CLIENT_ID =
            new ThreadLocal<>();

    // 获取锁的 Lua 脚本
    private static final DefaultRedisScript<Boolean> LOCK_SCRIPT =
            new DefaultRedisScript<>(
                    "if redis.call('setnx', KEYS[1], ARGV[1]) == 1 then " +
                    "redis.call('pexpire', KEYS[1], tonumber(ARGV[2])); " +
                    "return true; " +
                    "else return false; " +
                    "end", Boolean.class);

    // 延长锁过期时间的 Lua 脚本
    private static final DefaultRedisScript<Boolean> EXPIRE_SCRIPT =
            new DefaultRedisScript<>(
                    "if redis.call('get', KEYS[1]) == ARGV[1] then " +
                    "redis.call('pexpire', KEYS[1], tonumber(ARGV[2])); " +
                    "return true; " +
                    "else return false; " +
                    "end", Boolean.class);

    // 释放锁的 Lua 脚本
    private static final DefaultRedisScript<Boolean>  UNLOCK_SCRIPT =
            new DefaultRedisScript<>(
                    "if redis.call('get', KEYS[1]) == ARGV[1] then " +
                    "redis.call('del', KEYS[1]); " +
                    "return true; " +
                    "else return false; " +
                    "end", Boolean.class);

    @Resource
    public StringRedisTemplate stringRedisTemplate;

    @Override
    public boolean lock(String lockKey, int lockExpire) {
        String clientId = getClientId();
        try {
            String[] keys = {lockKey};
            String[] args = {clientId, String.valueOf(lockExpire)};
            Boolean result = stringRedisTemplate.execute(LOCK_SCRIPT, Arrays.asList(keys), (Object[]) args);
            return result != null && result;
        } catch (Exception ex) {
            return false;
        }
    }

    @Override
    public boolean lock(String lockKey, int lockExpire, int maxTry) {
        String clientId = getClientId();
        for (int i = 1; i <= maxTry; i++) {
            try {
                String[] keys = {lockKey};
                String[] args = {clientId, String.valueOf(lockExpire)};
                Boolean result = stringRedisTemplate.execute(LOCK_SCRIPT, Arrays.asList(keys), (Object[]) args);
                if (result != null && result) {
                    return true;
                }
                if ( i == maxTry ) {
                    break;
                }
            } catch (Exception ex) {
                break;
            }
            try {
                Thread.sleep(100);
            } catch (InterruptedException ex) {
                break;
            }
        }
        return false;
    }

    @Override
    public boolean hasKey(String lockKey) {
        return Boolean.TRUE.equals(stringRedisTemplate.hasKey(lockKey));
    }

    @Override
    public boolean expire(String lockKey, int lockExpire) {
        String clientId = getClientId();
        String[] keys = {lockKey};
        String[] args = {clientId, String.valueOf(lockExpire)};
        Boolean result = stringRedisTemplate.execute(EXPIRE_SCRIPT, Arrays.asList(keys), (Object[]) args);
        return result != null && result;
    }

    @Override
    public boolean unlock(String lockKey) {
        String clientId = getClientId();
        String[] keys = {lockKey};
        String[] args = {clientId};
        Boolean result = stringRedisTemplate.execute(UNLOCK_SCRIPT, Arrays.asList(keys), (Object[]) args);
        return result != null && result;
    }

    private static String getClientId() {
        String clientId = CLIENT_ID.get();
        if (StringUtils.isBlank(clientId)) {
            clientId = UUID.randomUUID().toString();
            CLIENT_ID.set(clientId);
        }
        return clientId;
    }
}
