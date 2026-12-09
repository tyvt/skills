# Summary
On 2026-12-09 at 17:03, a fresh local zhi2-autonomy process started with PID 38496: Nacos registration for `192.168.1.129:9606` finished, Tomcat listened on 9606, and `Started application in 18.146 seconds` was logged in `/tmp/zhi2-autonomy-run5.log`, despite Seata `Failed to get available servers: null` errors.
# 2026-12-09 (Wednesday) ChatLog:
**user [peer=gitlab.zhi.com-zhishu-estate-manage]**: ...=== jar procs ===
=== run5.log ===
-- markers --
2026-12-09 17:03:13.609 ERROR 38496 --- [           main] i.s.c.r.netty.NettyClientChannelManager  : Failed to get available servers: null
2026-12-09 17:03:15.941 ERROR 38496 --- [           main] i.s.c.r.netty.NettyClientChannelManager  : Failed to get available servers: null
2026-12-09 17:03:24.022  INFO 38496 --- [           main] o.s.b.w.embedded.tomcat.TomcatWebServer  : Tomcat started on port(s): 9606 (http) with context path ''
2026-12-09 17:03:24.035  INFO 38496 --- [           main] c.a.c.n.registry.NacosServiceRegistry    : nacos registry, DEFAULT_GROUP zhi2-autonomy 192.168.1.129:9606 register finished
2026-12-09 17:03:24.112  INFO 38496 --- [           main] o.s.boot.SpringApplication               : Started application in 18.146 seconds (JVM running for 18.675)...
...
**assistant [peer=gitlab.zhi.com-zhishu-estate-manage]**: 服务在 17:03:24 确实成功启动并注册了 nacos（`Started application` + `nacos registry ... register finished`），但当前 9606 已无监听、jar 进程也不在了。不过你的反馈关键信息是"连到服务了但数据仍空"——这更可能是**查询逻辑/数据链路**问题，不是启动问题。先取证：本次请求是否落到本机、`getMaintainResult` 内部为何返回空。

先并行看两块证据（不重跑已完成的代码改动，只读诊断）：

<!-- MEMORY_FIELDS
{
  "event_name": "autonomy_restarted",
  "goal": "Restart local service",
  "summary": "On 2026-12-09 at 17:03, a fresh local zhi2-autonomy process started with PID 38496: Nacos registration for `192.168.1.129:9606` finished, Tomcat listened on 9606, and `Started application in 18.146 seconds` was logged in `/tmp/zhi2-autonomy-run5.log`, despite Seata `Failed to get available servers: null` errors.",
  "ranges": "92-97,117",
  "source_extraction_id": "08c45e02e35d45adb5515a6730edba07",
  "version": 1,
  "memory_type": "events"
}
-->