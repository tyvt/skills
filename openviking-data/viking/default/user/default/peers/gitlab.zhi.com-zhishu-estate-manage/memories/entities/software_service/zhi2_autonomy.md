# zhi2-autonomy（实体记录）


# zhi2-autonomy
zhi2-autonomy 是一个 Java Spring Boot 后端服务，本次从 estate-manage 仓库本地启动。

## 配置
- 2026-12-09，用户确认 `wuxi-xishan-benefit` 为本次启动的目标 Nacos 命名空间。
- 本地 `bootstrap.yml` 把 `spring.profiles.active` 设为 `test`，而上一次运行日志显示激活的 profile 是 `dev`。
- 本地 `bootstrap.yml` 把 Nacos 发现与配置的 `server-addr` 设为 `192.168.1.110:18848`，命名空间设为 `zscloud`。
- 本地 `bootstrap.yml` 把 Tomcat 端口设为 `9606`。
- 共享配置 data ID 包括 `application.yml`、`shared-druid.yml`、`shared-redis.yml` 和 `shared-seata.yml`。

## 构建
- 服务 jar 路径为 `D:/repository/estate-manage/zhi2-autonomy/zhi2-autonomy-server/target/zhi2-autonomy-server.jar`。

## 凭据
- 本环境的 Nacos 凭据通过 `nacos-taicang-dev` 等隐私凭据引用；用户名解析为 `nacos`。

## Redis 与启动
- 2026-12-09，运行时命令使用 `--spring.profiles.active=dev`、Nacos 配置/发现地址 `nacos.dev.zhi.com:8848`、命名空间 `wuxi-xishan-benefit` 和端口 `9606`。
- `RedissonConfig.java` 在启动时用 `redis://<spring.redis.host>:<spring.redis.port>`（数据库 1，密码可选）创建 `redissonClient`。
- 2026-12-09 重启前，Nacos 的 `shared-redis.yml` 使用 `host: redis` 和 `port: 6379`；由于本地无法解析 `redis`，启动失败并报 `UnknownHostException: Failed to resolve 'redis' after 2 queries`。
- 2026-12-09，用户把 `shared-redis.yml` 改为 `host: 192.168.1.12`、`port: 6379`、密码为空，并要求再次重启。
- 2026-12-09，仓库中未找到启动脚本。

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