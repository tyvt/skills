# Story1546 本地后端服务
2026-12-11 Story1546 C 端 H5 联调使用的后端是 `zhi3-presale`，直连端口与 H5 `.env` 的 `VITE_BASE_API` 一致。

## 工程与启动
- 工程位于 `D:/repository/苏州市房地产检测V3后端仓库-wt-story1546-cend`，分支 `feature/story1546-cend`，模块 `zhi3-presale`，jar 为 `D:/repository/苏州市房地产检测V3后端仓库-wt-story1546-cend/zhi3-presale/target/zhi3-presale-3.0.0-SNAPSHOT.jar`。
- `bootstrap.yml` 配置 `server.port: 9213`、应用名 `zhi3-presale`、active profile `dev`，Nacos 用户名 `nacos`，密码在记录中已 `[REDACTED]`。
- 本机 JDK 记录：temurin8 在 `D:/sdk/apps/temurin8-jdk/current/bin/java.exe` 显示 `1.8.0_504`；可用目录含 temurin17、temurin21、temurin8，OpenJDK 21 显示 `21.0.13` 2026-10-20 LTS。
- 2026-12-11 手动启动命令使用 `D:/sdk/apps/temurin21-jdk/current/bin/java.exe -jar D:/repository/苏州市房地产检测V3后端仓库-wt-story1546-cend/zhi3-presale/target/zhi3-presale-3.0.0-SNAPSHOT.jar`；若改过后端代码，需在该 worktree 重新 `mvn package` 再启动 jar。

## Nacos 与依赖
- Nacos discovery/config 地址均为 `nacos.dev.zhi.com`，命名空间 `suzhou-shiqu-fangchanzonghe`，共享配置 data-id 为 `application.yml`、`shared-druid.yml`、`shared-redis.yml`、`shared-seata.yml`、`frontend-config.yml`、`zhi3-presale.yml`。
- 配置允许 `spring.main.allow-bean-definition-overriding: true`；multipart 最大文件 100MB、最大请求 1000MB。
- 部署面板历史登记过网关 `8080`，但当前 H5 直连 `9213` 一般不必启动 `zhi3-gateway`；只有走网关统一入口时才需要 8080。

## 联调状态
- 2026-12-11 启动前 `9213`、`8080`、`9214` 均未监听；首次后台启动因 `RedirectStandardOutput` 与 `RedirectStandardError` 相同失败，第二次后台作业 `pwsh-c70964b3b12941f3` 成功。
- 成功启动后 PID 为 `38296`，`9213 LISTEN`，日志为 `%TEMP%/zhi3-presale-9213-20261211-093620.out.log` 与 `.err.log`，err 日志为空；一次请求返回 HTTP 400。
- 主仓库与 worktree 中 `docs/本地联调指南.md` 均不存在，不能依赖该文件做联调。

<!-- MEMORY_FIELDS
{
  "category": "租赁H5环境",
  "name": "story1546_backend",
  "source_extraction_id": "f1de039100784cafb19bc964722492db",
  "version": 1,
  "memory_type": "entities"
}
-->