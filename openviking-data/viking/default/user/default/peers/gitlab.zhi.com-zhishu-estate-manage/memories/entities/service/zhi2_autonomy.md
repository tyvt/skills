# zhi2-autonomy
A local Spring Boot service in the estate-manage repository used for autonomy decision records.

## Description
- It starts locally on port 9606.
- It registers to Nacos in namespace `wuxi-xishan-benefit` as `zhi2-autonomy`.
- Its jar path is `D:/repository/estate-manage/zhi2-autonomy/zhi2-autonomy-server/target/zhi2-autonomy-server.jar`.

## Local Startup
- Startup requires `-Dfile.encoding=UTF-8`; otherwise Nacos Chinese configuration can cause `MalformedInputException` and empty config.
- Startup requires Nacos username and password; missing credentials can cause 403, empty config, and `CannotFindDataSource`.
- Both config and discovery namespaces must be passed explicitly as `wuxi-xishan-benefit`, and JPush app-key/master-secret must also be passed explicitly.
- On MSYS, use `powershell -NoProfile -Command "Stop-Process -Id <pid> -Force"` instead of `taskkill //PID`, which is escaped incorrectly.

## Configuration
- Nacos server address for config and discovery is `nacos.dev.zhi.com:8848`; namespace `wuxi-xishan-benefit` exists and credentials use username `nacos` with privacy credential `nacos-taicang-dev` v2.
- Shared Nacos configuration includes `shared-redis.yml` from namespace `wuxi-xishan-benefit`.
- `shared-redis.yml` currently uses `host: 192.168.1.12`, `port: 6379`, and an empty password; this is a user decision and should not be reverted.
- The local environment has no Redis server and no Docker.

## Code Anchors
- `RedissonConfig.java:24` defines `redissonClient` and sets `redis://<host>:<port>` as a forced startup bean.
- `bootstrap.yml:18-35` defines Nacos discovery/config namespace and shared-configs.
- `APPDecisionController.java:41,148` exposes `/v2.0/autonomy/AppDecision/getMaintainResult`; `APPDecisionServiceImpl.java:977-1020` contains the completed selfDecisionRangeIds self-check fallback and should not be redone.


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhishu-estate-manage",
  "category": "service",
  "name": "zhi2_autonomy",
  "source_extraction_id": "08c45e02e35d45adb5515a6730edba07",
  "version": 1,
  "memory_type": "entities"
}
-->