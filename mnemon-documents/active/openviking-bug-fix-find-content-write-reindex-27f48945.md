---
id: "27f48945-35bf-4556-bc07-e2ab477eefaf"
title: "OpenViking bug_fix 管道写入与 find 池滞后（content_write / reindex 闸门）"
description: "记忆管道向 bug_fix 确定性写入后，read/grep 可用但 ov find JSON 池未收录；根因是 content_write pending 与 admin_reindex 长跑。扩量前应等队列清空并验收 find。"
status: "active"
created_at: "2026-12-11T03:25:17.739Z"
updated_at: "2026-12-11T03:25:17.739Z"
content_hash: "3a822d73c85553d1eabdf1140883a03a893e598f819409cbee8ca95292728ed5"
source_paths:
  - "scripts/memory-pipeline/write_memory.py"
  - "scripts/memory-pipeline/extract_decisions.py"
  - "scripts/memory-pipeline/extract_state.json"
session_ids:
  - "mnemon-review-v1-a66afe77-5f79-4202-a4b0-3346d694ed63"
memory_body_ids:
  []
---

# 背景

在 `estate-manage/common-utils` 上对 `bug_fix` 类别做小仓 dry-run / `--wait` 写入后，需要确认消费层（`ov find -o json` / MCP find）能否召回新 URI，再决定是否继续扩仓。

# 已验证事实（2026-03 会话检查点）

## 写入层

- `estate-manage/common-utils` + `bug_fix`：dry-run 4 条（含禅道 44060/43935）；`--wait` 结果 **written=4，verify_failed=0**；`extract_state.json` 已记录 4 条 `category_keys`。
- 同住仓 `同住这个/common-utils` 同 SHA 去重，**0 写**（预期）。
- 同仓 `config` / `deploy_env`：dry-run **0**。`bug_root_cause` 全仓仍为 0（既有信号词下）。
- 已准备未写：`同住这个/common-gateway` dry-run 1 条（`fe7b0145`）。

## 消费层（find 池）— 新 URI 未进语义池

| 检查 | 新 URI（例 `.../common-utils-048defb2-bug_fix`） |
|------|--------------------------------------------------|
| `glob` / `read` / MCP | 文件在盘，正文可读 |
| `ov find -o json` 池 | 仍仅 **3 条旧手工记忆**，语义 query rank=0 |
| `grep` token `048defb2` | 命中 |
| MCP `find`（同 scope） | 未出现 `estate-manage/common-utils-*` |

**结论**：写失败不是主因；**索引/异步任务未跑完**导致 find 未对齐。

## 队列与 reindex 证据

1. **`content_write` pending**：4 条 URI `viking://user/default/memories/entities/bug_fix/estate-manage/common-utils-*`（mode replace），与本轮 `--wait` 时间一致 → 队列卡住时语义索引很可能等待这批任务。
2. **`admin_reindex` running**：resource `viking://user/default/memories/entities/bug_fix/estate-manage`，已跑 600s+（stage `queued`）；CLI `ov reindex` 超时不代表请求未入队。
3. **`bug_root_cause/estate-manage` reindex** 长时间 running，会拖慢全站索引。

## 与 bug_root_cause 对比

- `bug_root_cause`：锚点内容已在 find 池（`recall_diagnose` 全绿）。
- **管道新写 `bug_fix`**：当前卡在 **content_write + reindex**；扩量闸门应设在这里，而非继续扫 141 仓全量 dry-run。

# 操作建议（扩量前闸门）

1. `ov task list`：盯上述 4 条 `content_write` → **success**；若长期 pending，按历史方式处理僵尸队列，**勿再批量 `--wait` write**。
2. `admin_reindex`（`bug_fix/estate-manage`）→ **finished** 后再验收：  
   `python -c` + `memory_rerank_lib.ov_find_cli('048defb2', scope=bug_fix/)` → **pool>3 且 rank>0**。
3. 通过后再：**单仓** `--only <group/name> --wait --limit 5`，每批 5 条后必验收 find；避免全仓 dry-run。
4. `reindex` CLI 超时：可 `ov config` 加长 timeout，或只盯 `ov task list` 完成，勿重复堆 reindex。
5. 仍不做：`-G` 写入、decision retrofit、`bug_root_cause` 硬扩信号（除非先改 config 再对比 dry-run）。

# 相关脚本路径

- `scripts/memory-pipeline/write_memory.py` — Phase0 确定性写入（ov CLI，非 memory_store）
- `scripts/memory-pipeline/extract_decisions.py` — discover / main
- `scripts/memory-pipeline/extract_state.json` — `category_keys` 去重状态

# 下一轮接续触发语（用户侧）

「等 reindex 完成后自动验收 + 再扫下一仓」（如 `common-framework` / `common-gateway`）或指定仓库名；或仅「轮询 task + 一条 find 验收脚本」，队列清后再写 `common-gateway`。
