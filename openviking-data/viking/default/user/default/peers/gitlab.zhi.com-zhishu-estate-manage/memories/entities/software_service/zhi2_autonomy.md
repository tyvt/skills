# zhi2-autonomy
zhi2-autonomy is a Java Spring Boot backend service being launched locally from the estate-manage repository.

## Configuration
- On 2026-12-09, the user identified `wuxi-xishan-benefit` as the target Nacos namespace for this launch.
- The local `bootstrap.yml` sets `spring.profiles.active` to `test`, while the previous run log showed active profile `dev`.
- The local `bootstrap.yml` sets Nacos discovery and config `server-addr` to `192.168.1.110:18848` and namespace to `zscloud`.
- The local `bootstrap.yml` sets Tomcat port to `9606`.
- Shared config data IDs include `application.yml`, `shared-druid.yml`, `shared-redis.yml`, and `shared-seata.yml`.

## Build
- The service jar path is `D:/repository/estate-manage/zhi2-autonomy/zhi2-autonomy-server/target/zhi2-autonomy-server.jar`.

## Credentials
- Nacos credentials for this environment are referenced through privacy credentials such as `nacos-taicang-dev`; the username resolved to `nacos`.

## Redis and Startup
- On 2026-12-09, runtime commands used `--spring.profiles.active=dev`, Nacos config/discovery server-addr `nacos.dev.zhi.com:8848`, namespace `wuxi-xishan-benefit`, and port `9606`.
- `RedissonConfig.java` creates `redissonClient` at startup using `redis://<spring.redis.host>:<spring.redis.port>`, database 1, and an optional password.
- Before the 2026-12-09 restart, Nacos `shared-redis.yml` used `host: redis` and `port: 6379`; without local `redis` resolution, startup failed with `UnknownHostException: Failed to resolve 'redis' after 2 queries`.
- On 2026-12-09, the user changed `shared-redis.yml` to `host: 192.168.1.12`, `port: 6379`, empty password, and asked for another restart.
- On 2026-12-09, no start scripts were found in the repository.

<!-- MEMORY_FIELDS
{
  "category": "software_service",
  "name": "zhi2_autonomy",
  "source_extraction_id": "ef3c0d627df648048cda27ad0dfa0f23",
  "peer_id": "gitlab.zhi.com-zhishu-estate-manage",
  "version": 2,
  "memory_type": "entities"
}
-->