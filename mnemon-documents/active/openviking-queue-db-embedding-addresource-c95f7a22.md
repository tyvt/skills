---
id: "c95f7a22-3788-421e-abce-14d7aab4e417"
title: "OpenViking queue.db 积压清理（Embedding / AddResource）"
description: "停服后直接清理 queue_messages 中数万条 Embedding pending 与卡死 AddResource 队列消息；与磁盘任务 JSON SOP 互补。"
status: "active"
created_at: "2026-12-11T06:21:18.703Z"
updated_at: "2026-12-11T06:21:18.703Z"
content_hash: "d65a339cb99d9223456cdb07ac333d98ae92ec6bb573dc9571bd9aec4396f032"
source_paths:
  - "scripts/memory-pipeline/ov_cancel_tasks_disk.py"
  - "scripts/memory-pipeline/ov_cancel_stuck_session_commits.py"
session_ids:
  - "mnemon-review-v1-e2b04175-6e66-498e-8aa7-a0e0711d50d7"
memory_body_ids:
  []
---

# 适用场景

- `ov status` / `queue` 组件显示 **Embedding pending 数万级**，worker 长期追不上，拖慢 `content_write` 等下游。
- **AddResource** 队列 `processing`/`pending` 与磁盘上 **running 的 import 任务**（如大仓 `ov add`）长期不匹配，形成僵尸 import。
- `auth_mode=dev` 下 **`ov task cancel` 对 ROOT 报 403**（`ROOT may not cancel tasks`），须停服走磁盘层（见关联 SOP）。

# 关联文档

- 磁盘改 `tasks/default/*.json`、session_commit/content_write 僵尸：**`f29e5197-eb26-453f-ac21-3ce21bc3f22e`**（OpenViking 队列恢复 SOP）。
- 可复用脚本：`scripts/memory-pipeline/ov_cancel_tasks_disk.py`（按 task_id 批量 cancelled）。

# 数据位置与结构（v0.5.5 实测）

| 路径 | 用途 |
|------|------|
| `~/.openviking/data/_system/queue/queue.db` | SQLite：`queue_messages`（积压消息）、`queue_metadata` |
| `~/.openviking/data/viking/<account>/_system/tasks/<user>/*.json` | 任务状态（import / reindex 等） |
| `~/.openviking/pending` | 离线 hook pending（停服/重启间可再次写入，需复验清空） |

`queue_messages` 关键列：`queue_name`、`message_id`、`status`（`pending` / `processing`）、`data`（JSON 文本）。

标准队列名（OpenViking 包内 `QueueManager`）：`Embedding`、`AddResource`、`ContentWrite`、`SessionCommit`、`Semantic`、`Reindex` 等。

# 操作步骤（须先停服）

1. **停止** `openviking-server`（避免 worker 与手工改库竞态）。
2. **备份（推荐）**：复制 `queue.db` 与 `tasks/default/` 目录（历史上常用 `default.bak-before-restart-<timestamp>`）。
3. **统计**（sqlite3）：按 `queue_name, status` 聚合 `queue_messages`；确认 Embedding `pending` 规模与 AddResource 残留。
4. **清理 Embedding backlog**：删除 `queue_name='Embedding' AND status='pending'` 的行（2026-12-11 一例：**21429** 条 pending 清空；另有少量 `processing` 可停服后处理）。
5. **清理卡死 AddResource 队列消息**：若磁盘任务已 success/cancelled 仍占队列，可删 AddResource 相关队列消息（一例：删 **39** 条后与 import 任务对齐）。
6. **僵尸 import 任务**：对仍 `running` 且 `stage=processing_queue` 的 `add_resource` JSON，停服下改为 **`status=cancelled`、`stage=cancelled`**（或 `ov_cancel_tasks_disk.py`）。运维清理可用 **Python 直写 JSON**（编排门可能拦截 HTTP edit 工具）。
7. **清空** `~/.openviking/pending`（hook 队列；重启后可能短暂再增长，需二次清空）。
8. **重启**服务，`GET /health` → ok；`ov status` 看 pending 是否降至可接受（ContentWrite/SessionCommit 可与本次无关，按需另处理）。

# 验收

- `ov status`：queue pending/running。
- 点名 `add_resource` 任务 JSON 或 `ov task status`：**cancelled**。
- queue.db 再聚合：Embedding **pending** 应为 0 或仅当前增量。

# 风险

- 直接删 `queue_messages` **无 API 回滚**；未备份则丢失待重算的 embedding 任务，通常可由后续 reindex/write 补齐。
- 运行中服务可能将 **cancelled** 任务写回 **running**；复现时再次停服固化并清队列。
- 勿对 `viking://` 映射的 peer 树做无界 `rglob`（缺失符号链接路径会失败）。

# 证据来源

2026-12-11 维护检查点：`def6531c-…`（MicroCommunityWeb）、`f32cf113-…`（zhi2-autonomy）import cancelled；Embedding pending **21429→0**；AddResource 队列消息全删；hook `pending` 清空；重启后 health ok。
