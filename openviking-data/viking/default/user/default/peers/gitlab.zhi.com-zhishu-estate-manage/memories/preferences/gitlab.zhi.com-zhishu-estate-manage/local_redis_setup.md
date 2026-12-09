- For local startup, the user does not want any local Redis-related setup or workarounds.
- Keep the `127.0.0.1 redis` hosts line and the portproxy rule forwarding `6379` to `192.168.1.100:16379` deleted; do not restore them.
- The user chose to update the shared Nacos `wuxi-xishan-benefit` `shared-redis.yml` instead of changing local Redis, and that change should not be reverted.
- Apart from the Nacos Redis configuration the user already changed, do not modify other shared Nacos configuration.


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