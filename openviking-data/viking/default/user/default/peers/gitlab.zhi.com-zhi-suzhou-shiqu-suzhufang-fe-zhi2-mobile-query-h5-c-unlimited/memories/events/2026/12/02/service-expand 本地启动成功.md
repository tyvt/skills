# service-expand 本地启动成功
2026-12-02，按负责人要求在本地启动 service-expand，namespace 使用 suzhou-shiqu-suzhufang-v2；JVM 加入 -Dfile.encoding=UTF-8 后启动成功：PID 31300，Tomcat 监听 9610，日志显示业务扩展模块启动成功，并注册到 Nacos（DEFAULT_GROUP@@service-expand 实例 192.168.1.129:9610 healthy=true，另有 192.168.1.116:9610）。
# 2026-12-02 (Wednesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited]**: 本地 service-expand 需要启动，namespace用suzhou-shiqu-suzhufang-v2
...
**assistant [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited]**: service-expand 稳定运行了：PID 31300，9610 LISTENING，`Tomcat started on port(s): 9610`，namespace `suzhou-shiqu-suzhufang-v2`（bootstrap.yml 默认）。关键修复是 JVM 加 `-Dfile.encoding=UTF-8` 解决 Nacos 配置的 `MalformedInputException`。

现在确认它注册到了 nacos（服务发现），再走 UV 验证。先查 nacos 实例列表：
**assistant [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited]**: service-expand 已按你的要求启动成功，namespace `suzhou-shiqu-suzhufang-v2`。先给阶段性结论，再收口 UV 验证。

**已达成（本轮核心指令）**
- service-expand PID 31300，`Tomcat started on port(s): 9610`，`业务扩展模块启动成功`。
- nacos 注册核实：`DEFAULT_GROUP@@service-expand` 实例含本机 `192.168.1.129:9610 healthy=true`（还有一台 `192.168.1.116:9610`）。
- **启动失败根因已修**：Windows 下 JVM 默认 GBK 解码 Nacos 配置 → `MalformedInputException: Input length = 1` → 数据源 0 个。加 `-Dfile.encoding=UTF-8` 后正常。注意不能加 `-Dsun.jnu.encoding=UTF-8`（会让 jar 中文路径乱码）。

现在收口 UV 验证。之前诊断公司网关 `/api/v3.0/visitLog/code` 返回 404，那是我按猜测拼的路径——先查 service-expand 真实的 visitLog 接口路径，避免拿错路径下结论：

<!-- MEMORY_FIELDS
{
  "event_name": "service-expand 本地启动成功",
  "goal": "确认服务启动成功",
  "summary": "2026-12-02，按负责人要求在本地启动 service-expand，namespace 使用 suzhou-shiqu-suzhufang-v2；JVM 加入 -Dfile.encoding=UTF-8 后启动成功：PID 31300，Tomcat 监听 9610，日志显示业务扩展模块启动成功，并注册到 Nacos（DEFAULT_GROUP@@service-expand 实例 192.168.1.129:9610 healthy=true，另有 192.168.1.116:9610）。",
  "ranges": "17,56-58",
  "source_extraction_id": "00e0b08ff93d4d8484c0aba67ac88880",
  "version": 1,
  "memory_type": "events"
}
-->