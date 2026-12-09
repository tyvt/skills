# Summary
On 2026-12-09, the clean restart failed because RedissonClient bean creation raised `UnknownHostException: Failed to resolve 'redis' after 2 queries` with Nacos `shared-redis.yml` using host `redis` and port 6379; port 9606 had no listener afterward.
# 2026-12-09 (Wednesday) ChatLog:
**user [peer=gitlab.zhi.com-zhishu-estate-manage]**: [cwd: resolvedFrom="D:\\repository\\estate-manage"; cwdSource="workingDirectory"]
started background job bash-eecddd8c98224fb5 ("Restart service in clean environment without redis changes")
**assistant [peer=gitlab.zhi.com-zhishu-estate-manage]**: 等约 30 秒验证启动三标志，并确认 redis 解析是否已不存在。
**user [peer=gitlab.zhi.com-zhishu-estate-manage]**: [cwd: resolvedFrom="D:\\repository\\estate-manage"; cwdSource="workingDirectory"]
=== markers ===
311:2026-12-09 16:51:31.831 ERROR 37148 --- [           main] o.s.boot.SpringApplication               : Application run failed
=== redis resolve in fresh JVM (should be absent) ===
=== 9606 ===
=== pid ===

[exit code: 0]
**assistant [peer=gitlab.zhi.com-zhishu-estate-manage]**: 干净环境启动失败了。看失败根因——这才是"启动方式"的关键。
**user [peer=gitlab.zhi.com-zhishu-estate-manage]**: [cwd: resolvedFrom="D:\\repository\\estate-manage"; cwdSource="workingDirectory"]
=== failure cause (last 60 lines) ===
Caused by: org.springframework.beans.BeanInstantiationException: Failed to instantiate [org.redisson.api.RedissonClient]: Factory method 'redissonClient' threw exception; nested exception is java.net.UnknownHostException: Failed to resolve 'redis' after 2 queries
	... 27 common frames omitted
Caused by: java.net.UnknownHostException: Failed to resolve 'redis' after 2 queries

=== Caused by chain ===
342:Caused by: org.springframework.beans.BeanInstantiationException: Failed to instantiate [org.redisson.api.RedissonClient]: Factory method 'redissonClient' threw exception; nested exception is java.net.UnknownHostException: Failed to resolve 'redis' after 2 queries
346:Caused by: java.net.UnknownHostException: Failed to resolve 'redis' after 2 queries

[exit code: 0]
**assistant [peer=gitlab.zhi.com-zhishu-estate-manage]**: 重启了，但启动**失败**——删掉 redis 解析后，报 `Failed to resolve 'redis'`，`redissonClient` bean 创建失败导致应用起不来。这是硬事实：不配 redis 解析，这个 jar 用现有参数就是起不来。

你说启动方式不对——先确认 redis 依赖的来源和项目是否有标准启动方式，再对齐你说的正确方式。
...
**user [peer=gitlab.zhi.com-zhishu-estate-manage]**: ...}
        return Redisson.create(config);
    }
}
=== nacos shared-redis.yml config ===
    host: redis
    port: 6379
    password: Redis_gqpVKeIEUGia1tQe
=== start scripts in repo ===

[exit code: 0]

<!-- MEMORY_FIELDS
{
  "event_name": "clean_restart_failed",
  "goal": "Diagnose restart failure",
  "summary": "On 2026-12-09, the clean restart failed because RedissonClient bean creation raised `UnknownHostException: Failed to resolve 'redis' after 2 queries` with Nacos `shared-redis.yml` using host `redis` and port 6379; port 9606 had no listener afterward.",
  "ranges": "40-52,64",
  "source_extraction_id": "ef3c0d627df648048cda27ad0dfa0f23",
  "version": 1,
  "memory_type": "events"
}
-->