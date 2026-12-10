# zhi2-autonomy 本地 Nacos 启动
这是用于在 port 9606 上本地启动 zhi2-autonomy，并将其注册到 nacos namespace wuxi-xishan-benefit 以供用户测试的操作手册。
## 必需的 Flags
- 必须传入 -Dfile.encoding=UTF-8，否则 nacos 中文 config 会引发 MalformedInputException，并且所有 config 加载为空。
- 必须通过 --spring.cloud.nacos.username/password 传入 nacos credentials，否则 403 会导致 config 加载为空。
- 必须显式同时设置 config 和 discovery 的 namespace=wuxi-xishan-benefit。
- 必须显式传入 --jpush.app-key 和 --jpush.master-secret。
## Redis 约束
- 本地启动时不要修改本地 redis：不要添加 hosts entry，也不要启用 netsh portproxy forwarding；用户明确说过本地启动不需要任何本地 redis 更改。
- wuxi-xishan-benefit 中的 nacos shared-redis.yml 控制 redis host/port/password；本地 CLI、JVM 和 JSON overrides 会被 nacos shared-configs 抑制。
## 已知陷阱
- 在 MSYS 中终止进程：taskkill //PID 的转义有误；请使用 powershell -NoProfile -Command "Stop-Process -Id <pid> -Force"。
- Token 401 的表现形式：无 token = token cannot be empty；伪造 token = 500；server Redis 中缺少 session key = invalid token。
- decision-range self-check fallback code 已经发布并推送；不要重做。

<!-- MEMORY_FIELDS
{
  "category": "technical_pattern",
  "name": "zhi2_autonomy_startup",
  "source_extraction_id": "7377997352ab4d3ab84153c91f4d2a10",
  "version": 1,
  "memory_type": "entities"
}
-->