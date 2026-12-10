# Summary
On 2026-12-10, ov find under viking://user/default/memories/entities/bug_root_cause/ for RLockUtil, DecisionRangeTable, zs-table fill-height, and data-property 2aea534b returned only two results: bug_root_cause/.overview.md and the delete ID mismatch memory.
# 2026-12-10 (Thursday) ChatLog:
**user [peer=github.com-tyvt-skills]**: ## RLockUtil
cmd: ov find --uri=viking://user/default/memories/entities/bug_root_cause/ -n 8 "RLockUtil"
2 results
Ranked by relevance · limit 8 final results

1. memory · Level 1 · score 0.700
   viking://user/default/memories/entities/bug_root_cause/.overview.md
   # Entities Overview **Category:** bug_root_cause - [delete_id_mismatch](./delete_id_mismatch.md)

2. memory · Level 2 · score 0.686
   viking://user/default/memories/entities/bug_root_cause/删除_ID_不匹配.md
   # 删除 ID 不匹配 在 planChange 中，`AppropriateTable.vue` 从所选行读取
   `planDetailId`，而后端返回的是 `fundPlanDetailId`，因此删除操作发送 `[null]`，该行仍然存在。...

## DecisionRangeTable
cmd: ov find --uri=viking://user/default/memories/entities/bug_root_cause/ -n 8 "DecisionRangeTable"
2 results
Ranked by relevance · limit 8 final results

1. memory · Level 2 · score 0.735
   viking://user/default/memories/entities/bug_root_cause/删除_ID_不匹配.md
   # 删除 ID 不匹配 在 planChange 中，`AppropriateTable.vue` 从所选行读取
   `planDetailId`，而后端返回的是 `fundPlanDetailId`，因此删除操作发送 `[null]`，该行仍然存在。...

2. memory · Level 1 · score 0.672
   viking://user/default/memories/entities/bug_root_cause/.overview.md
   # Entities Overview **Category:** bug_root_cause - [delete_id_mismatch](./delete_id_mismatch.md)

## zs-table fill-height
cmd: ov find --uri=viking://user/default/memories/entities/bug_root_cause/ -n 8 "zs-table fill-height"
2 results
Ranked by relevance · limit 8 final results

1. memory · Level 2 · score 0.701
   viking://user/default/memories/entities/bug_root_cause/删除_ID_不匹配.md
   # 删除 ID 不匹配 在 planChange 中，`AppropriateTable.vue` 从所选行读取
   `planDetailId`，而后端返回的是 `fundPlanDetailId`，因此删除操作发送 `[null]`，该行仍然存在。...

2. memory · Level 1 · score 0.641
   viking://user/default/memories/entities/bug_root_cause/.overview.md
   # Entities Overview **Category:** bug_root_cause - [delete_id_mismatch](./delete_id_mismatch.md)
**assistant [peer=github.com-tyvt-skills]**: 正在确认新写入记忆是否已进入检索索引（当前 `find` 在分类下几乎只命中 2 条）。
**user [peer=github.com-tyvt-skills]**: === keywords ===
cmd: ov search --uri=viking://user/default/memories/entities/bug_root_cause/ -n 10 --search-type keywords "RLockUtil"
ov search RLockUtil --search-type keywords -u viking://user/default/memories/entities/bug_root_cause/ -n 10

╭─ OpenViking API Error ───────────────────────────────────────────────╮
│ [INVALID_ARGUMENT] Keyword search is not supported by the configured │
│ vector backend, or full-text indexing is not enabled for the content │
│ field.                                                               │
╰──────────────────────────────────────────────────────────────────────╯
=== find estate-manage ===
cmd: ov find --uri=viking://user/default/memories/entities/bug_root_cause/ -n 10 "data-property 2aea534b"
2 results
Ranked by relevance · limit 10 final results

1. memory · Level 1 · score 0.692
   viking://user/default/memories/entities/bug_root_cause/.overview.md
   # Entities Overview **Category:** bug_root_cause - [delete_id_mismatch](./delete_id_mismatch.md)

2. memory · Level 2 · score 0.686
   viking://user/default/memories/entities/bug_root_cause/删除_ID_不匹配.md
   # 删除 ID 不匹配 在 planChange 中，`AppropriateTable.vue` 从所选行读取
   `planDetailId`，而后端返回的是 `fundPlanDetailId`，因此删除操作发送 `[null]`，该行仍然存在。...

<!-- MEMORY_FIELDS
{
  "event_name": "index_recall_check",
  "goal": "check index recall",
  "summary": "On 2026-12-10, ov find under viking://user/default/memories/entities/bug_root_cause/ for RLockUtil, DecisionRangeTable, zs-table fill-height, and data-property 2aea534b returned only two results: bug_root_cause/.overview.md and the delete ID mismatch memory.",
  "ranges": "76-101",
  "source_extraction_id": "7aa52e073fbd4aa68ed58d66be018390",
  "version": 1,
  "memory_type": "events"
}
-->