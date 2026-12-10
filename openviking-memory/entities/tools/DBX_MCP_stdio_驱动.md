---
audit_status: valid
last_checked: 2026-11-26T21:45:41+08:00
verdict_note: C-/Users/Administrator/.dbx/bin/dbx-mcp.exe 存在，DBX MCP 驱动记忆属实。
---
# DBX MCP stdio 驱动
本地的 `dbx-mcp.exe` 二进制文件，通过 PowerShell 以 stdio JSON-RPC 驱动，因此 SQL 脚本可以直接从磁盘执行。

## 描述
- 二进制文件位于 `C:\Users\Administrator\.dbx\bin\dbx-mcp.exe`，使用 stdio JSON-RPC，因此一个进程可以 initialize、open a session、begin a transaction、execute 并 commit，而无需将 SQL 文本推送到模型上下文中。
- `dbx_execute_batch` 只接受 `sql` 字符串并拒绝 `@file` 引用，因此一个 62KB 的生成脚本必须拆分成 chunk，或逐块输入。
- 通过 `dbx_open_session` 打开的 session 需要在 `begin` 之前设置 `enable_transactions=true`；batch 调用会路由到固定的 session，且 `transaction_state` 在多次调用之间保持 active。

## 已知陷阱
- 一次约 33KB 的 batch 调用挂起了 10+ 分钟，进程 CPU 接近零；必须拆分成较小的 chunk，或使用带进度标记的逐行执行。
- 除非在重定向的 stdin/stdout 流上设置 UTF-8，否则包含中文的语句会使驱动停滞。
- 当响应跨越多行时，line-based RPC reader 会失效，表现为无输出的表象挂起。
- PowerShell 的 `$args` 是保留的自动变量，不能用作脚本参数名。
- 在有未提交 transaction 时终止驱动或其 DBX 子进程会干净地回滚：在 2026-11-25，`MAX(id)` 未变化，并且之后目标范围中没有任何行。

## 使用事实
- 在运行完整 transaction 之前，用一个 probe 验证：open session → begin → 一次真实的 INSERT/UPDATE → rollback。
- 在 2026-11-25，它为 ZenTao 2026-11-15~11-23 的工时重算原子地提交了 344 条语句（新增 96 条 zt_task 行，ids 2806–2901）；瞬时路由故障在一次原样重试后成功。
- 写入 TEMP 的临时 driver/probe 脚本在运行后已删除，且没有遗留的 DBX 进程。

<!-- MEMORY_FIELDS
{
  "category": "tools",
  "name": "dbx_mcp_driver",
  "source_extraction_id": "c3c4847bc5dd44d3b75da70633727d1f",
  "version": 1,
  "memory_type": "entities"
}
-->