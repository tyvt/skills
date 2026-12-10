package com.zhishu.autonomy.lock;

public interface DistributedLockService {
    boolean lock(String lockKey, int lockExpire);

    boolean lock(String lockKey, int expire, int maxTry);

    boolean hasKey(String lockKey);

    boolean expire(String lockKey, int lockExpire);

    boolean unlock(String lockKey);
}
