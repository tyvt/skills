# Summary
After the 2026-12-09 17:03 startup and the user's empty-result test, a check showed no 9606 listener and no running zhi2-autonomy jar process.
# 2026-12-09 (Wednesday) ChatLog:
**user [peer=gitlab.zhi.com-zhishu-estate-manage]**: [cwd: resolvedFrom="D:\\repository\\estate-manage"; cwdSource="workingDirectory"]
=== 9606 ===
NO_9606_LISTENER
=== jar procs ===
=== run5.log ===
-- markers --
2026-12-09 17:03:13.609 ERROR 38496 --- [           main] i....
...
**assistant [peer=gitlab.zhi.com-zhishu-estate-manage]**: 服务在 17:03:24 确实成功启动并注册了 nacos（`Started application` + `nacos registry ... register finished`），但当前 9606 已无监听、jar 进程也不在了。不过你的反馈关键信息是"连到服务了但数据仍空"——这更可能是**查询逻辑/数据链路**问题，不是启动问题。先取证：本次请求是否落到本机、`getMaintainResult` 内部为何返回空。

先并行看两块证据（不重跑已完成的代码改动，只读诊断）：

<!-- MEMORY_FIELDS
{
  "event_name": "service_exited",
  "goal": "Record service exit",
  "summary": "After the 2026-12-09 17:03 startup and the user's empty-result test, a check showed no 9606 listener and no running zhi2-autonomy jar process.",
  "ranges": "91-92,117",
  "source_extraction_id": "08c45e02e35d45adb5515a6730edba07",
  "version": 1,
  "memory_type": "events"
}
-->