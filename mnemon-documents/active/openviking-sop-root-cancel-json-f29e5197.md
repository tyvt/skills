---
id: "f29e5197-eb26-453f-ac21-3ce21bc3f22e"
title: "OpenViking 队列恢复 SOP（ROOT 禁 cancel、磁盘任务 JSON）"
description: "当 ov task cancel 对 ROOT 返回 403 或 session_commit/content_write 长期 pending 时，停服改磁盘任务 JSON、清实体锁、复用 memory-pipeline 脚本；与 find 池滞后闸门文档配合使用。"
status: "active"
created_at: "2026-12-11T04:23:09.470Z"
updated_at: "2026-12-11T04:23:09.470Z"
content_hash: "d6ead7ba9fb4143d50cdf3a0cd25961b012928c23cb6aea8f38e9a3de33a7c20"
source_paths:
  - "scripts/memory-pipeline/ov_cancel_tasks_disk.py"
  - "scripts/memory-pipeline/ov_cancel_stuck_session_commits.py"
  - "scripts/memory-pipeline/write_memory.py"
  - "scripts/memory-pipeline/memory_rerank_lib.py"
session_ids:
  - "mnemon-review-v1-6cc7ba87-c5a1-457f-9c5c-e6928aa567e6"
memory_body_ids:
  []
---

# 适用场景

- `ov task cancel` 对 **ROOT** 返回 **403**（`ROOT may not cancel tasks`），会话锁被卡死任务占用。
- `ov task list` 显示大量 **`session_commit` running/failed** 或同 URI 多条 **`content_write` pending**，`ov write --wait` / `ov wait` / MCP 写入 **超时**，但 `/health` 仍正常。
- 文件已在盘（`read`/`grep` 命中），**`ov find -o json` 消费池未收录**（见关联文档中的扩量闸门）。

# 已验证限制（v0.5.5）

| 现象 | 说明 |
|------|------|
| ROOT cancel | API/CLI cancel **不可用**，须磁盘层改任务状态 |
| 清锁后仍 pending | **嵌入 backlog**（日志中单次 embedding 约 7–15s）可使 **content_write worker 长期不消费**，非仅锁问题 |
| 重复 pending | 同一 URI 可积压 **多条** `content_write` pending，需收敛为单次 write 或磁盘取消重复项 |

# 磁盘 SOP（与 2026-11-26 历史会话一致）

1. **停服** OpenViking（避免改写与运行中 worker 竞态）。
2. **备份**任务目录：`~/.openviking/data/viking/default/_system/tasks/default/` → `default.bak-before-restart-<timestamp>`。
3. 编辑对应 `*.json`：将需清理任务标为 **`cancelled`** 或卡住的 **`session_commit`** 标 **`failed`**，填写 `error`（如 `手动清理僵尸 <date>`）。
4. 删除卡死实体目录下的 **`.exact.ovlock*`**（例：`memories/entities/bug_fix/.../.exact.ovlock.<repo>.<hash>`）。
5. **重启**服务，确认 `GET /health` 正常。
6. **验收 find 池**（队列真清空后）：见关联文档中的 `ov_find_cli` / pool 检查；通过前 **勿批量 `--wait` write**。

# 可复用脚本（skills 仓）

路径均相对于 `scripts/memory-pipeline/`：

- **`ov_cancel_tasks_disk.py`** — 按任务 id 批量磁盘取消（点名僵尸任务）。
- **`ov_cancel_stuck_session_commits.py`** — 扫描并标记长时间卡住的 `session_commit`（例：≥30 分钟）。

每次执行前脚本会备份 `tasks/default`；操作记录写入 cancelled/failed 的 `error` 字段便于 `ov task status` 核对。

# 收尾与权限

- 拉长 **`ov config` request timeout** 后再跑 **`ov wait`** 或 **单条** `ov write --from-file --wait`，等待 pending `content_write` 完成；避免堆叠多次 write。
- 若仍无 worker 消费，需 **非 ROOT 凭据** 或管理端取消重复 pending，或再次停服只保留一条 pending 后单写。
- **admin_reindex** CLI 超时 ≠ 未入队；以 `ov task list` 状态为准，勿重复堆 reindex。

# 关联文档

- **bug_fix 写入与 find 池滞后**：`27f48945-35bf-4556-bc07-e2ab477eefaf`（扩量闸门、`content_write`/`admin_reindex` 验收命令与脚本索引）。

# 证据来源

2026-12-11 检查点：5 个点名任务已 cancelled；约 31 个超时 `session_commit` 标 failed；`common-utils-048defb2-bug_fix` 仍 2 条 `content_write` pending，pool 未进 find。
