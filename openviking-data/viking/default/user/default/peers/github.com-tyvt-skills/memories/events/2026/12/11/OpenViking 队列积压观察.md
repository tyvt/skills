# Summary
2026-12-11 06:38，github.com-tyvt-skills 查看 OpenViking 状态，服务显示 Connected (Unhealthy)：队列 unhealthy，有 150 个待处理、14 个进行中、2 个错误；vikingdb、models、lock、retrieval、filesystem 均显示 healthy，其中 retrieval 记录 115 次查询、20.0% 零结果率，filesystem 有 3 个挂载点、1.3M 次操作；VLM 为 auto/hy4flash-free，Embedding 为 bge-m3-ov，服务地址为 http://127.0.0.1:1933。
# 2026-12-11 (Friday) ChatLog:
**user [peer=github.com-tyvt-skills]**: ...OPENVIKING STATUS

Config
  Active        unknown (Custom)
  Server        http://127.0.0.1:1933
  Config home   ~/.openviking

System
  Status        Connected (Unhealthy)
  Pending       150
  In progress   14
  Errors        2

Models
  VLM           auto/hy4flash-free
  Embedding     bge-m3-ov

Components
  Component      Health     Summary
  queue          unhealthy  150 pending, 14 running, 2 errors
  vikingdb       healthy    unknown
  models         healthy    VLM + embedding available
  lock           healthy    unknown
  retrieval      healthy    115 queries, 20.0% zero-result rate
  filesystem     healthy    3 mounts, 1.3M ops

Details
  ov status --verbose       Show full component tables
  ov observer queue         Inspect queue details
  ov observer models        Inspect model usage

=== pending dir ===...

<!-- MEMORY_FIELDS
{
  "event_name": "OpenViking 队列积压观察",
  "goal": "记录服务状态",
  "summary": "2026-12-11 06:38，github.com-tyvt-skills 查看 OpenViking 状态，服务显示 Connected (Unhealthy)：队列 unhealthy，有 150 个待处理、14 个进行中、2 个错误；vikingdb、models、lock、retrieval、filesystem 均显示 healthy，其中 retrieval 记录 115 次查询、20.0% 零结果率，filesystem 有 3 个挂载点、1.3M 次操作；VLM 为 auto/hy4flash-free，Embedding 为 bge-m3-ov，服务地址为 http://127.0.0.1:1933。",
  "ranges": "1-7",
  "source_extraction_id": "5f9c52a170b14154a5bd9de299f8c2d3",
  "version": 1,
  "memory_type": "events"
}
-->