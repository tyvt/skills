
- 本地启动时，用户不希望有任何本地 Redis 相关的设置或变通做法。
- 保留 `127.0.0.1 redis` 这行 hosts 配置，但删除将 `6379` 转发到 `192.168.1.100:16379` 的 portproxy 规则；不要恢复它们。
- 用户选择更新共享的 Nacos `wuxi-xishan-benefit` `shared-redis.yml`，而不是改动本地 Redis，该改动不应被回退。
- 除了用户已经改过的 Nacos Redis 配置外，不要修改其他共享 Nacos 配置。


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhishu-estate-manage",
  "user": "gitlab.zhi.com-zhishu-estate-manage",
  "topic": "local_redis_setup",
  "source_extraction_id": "08c45e02e35d45adb5515a6730edba07",
  "version": 1,
  "memory_type": "preferences"
}
-->