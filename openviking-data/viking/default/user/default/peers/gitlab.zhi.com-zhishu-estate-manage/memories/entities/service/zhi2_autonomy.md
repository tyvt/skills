# zhi2-autonomy（实体记录）


# zhi2-autonomy
estate-manage 仓库中一个本地 Spring Boot 服务，用于自主性决策记录。

## 描述
- 它在本地 9606 端口启动。
- 它以命名空间 `wuxi-xishan-benefit` 向 Nacos 注册为 `zhi2-autonomy`。
- 其 jar 路径为 `D:/repository/estate-manage/zhi2-autonomy/zhi2-autonomy-server/target/zhi2-autonomy-server.jar`。

## 本地启动
- 启动需要 `-Dfile.encoding=UTF-8`；否则 Nacos 中文配置会导致 `MalformedInputException` 和配置为空。
- 启动需要 Nacos 用户名和密码；缺少凭据会导致 403、配置为空以及 `CannotFindDataSource`。
- 配置和发现命名空间都必须显式传入 `wuxi-xishan-benefit`，极光的 app-key/master-secret 也必须显式传入。
- 在 MSYS 上，应使用 `powershell -NoProfile -Command "Stop-Process -Id <pid> -Force"`，而不是 `taskkill //PID`，后者转义不正确。

## 配置
- 配置与发现的 Nacos 服务器地址为 `nacos.dev.zhi.com:8848`；命名空间 `wuxi-xishan-benefit` 存在，凭据使用用户名 `nacos` 以及隐私凭据 `nacos-taicang-dev` v2。
- 共享 Nacos 配置包含来自命名空间 `wuxi-xishan-benefit` 的 `shared-redis.yml`。
- `shared-redis.yml` 当前使用 `host: 192.168.1.12`、`port: 6379` 和空密码；这是用户的决定，不应回退。
- 本地环境没有 Redis 服务器，也没有 Docker。

## 代码锚点
- `RedissonConfig.java:24` 定义了 `redissonClient`，并把 `redis://<host>:<port>` 设为强制启动 Bean。
- `bootstrap.yml:18-35` 定义了 Nacos 发现/配置命名空间与 shared-configs。
- `APPDecisionController.java:41,148` 暴露 `/v2.0/autonomy/AppDecision/getMaintainResult`；`APPDecisionServiceImpl.java:977-1020` 包含已完成的 selfDecisionRangeIds 自检回退，不要重做。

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