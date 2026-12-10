# 摘要
2026-12-10，bug_root_cause 子树 ov reindex 仍返回 [CONFLICT] already has a reindex in progress，extract --wait 与 changed_files_ab 因 busy 未执行；MCP glob 子树仅 17 条（<20），验收未达成；ContentWrite 队列积压约 9067 条。
# 2026-12-10 (Thursday) ChatLog:
**user [peer=github.com-tyvt-skills]**: ## 交接原因与阈值证据

- hop=23：执行「reindex 无 CONFLICT → extract」；`ov reindex` 仍 **CONFLICT**；`extract --wait` / `changed_files_ab` 未执行。

## 原始目标

20–30 条 bug_root_cause 小批 + 每批后台 reindex；fallback-grep 默认开；全量/retrofit 搁置。完成判定：7 条写入 + glob≥20 + find vs rerank 重跑且 find 改善。

## 已完成

- hop=23：读 hop22 交接 §2/§4；回报目标与待办。
- `ov reindex viking://user/default/memories/entities/bug_root_cause` → CONFLICT。
- `ov status`：Reindex **In Progress=1**；ContentWrite Pending 高（队列积压）。
- MCP glob 子树现 **17** 条 `*bug_root_cause*.md`。

## 未完成

1. reindex 无 CONFLICT 后：`python extract_decisions.py --cat bug_root_cause --limit 7 --wait`（cwd=`scripts/memory-pipeline`）。...
...
**user [peer=github.com-tyvt-skills]**: ...ov observer models        Inspect model usage
ov reindex viking://user/default/memories/entities/bug_root_cause

╭─ OpenViking API Error ───────────────────────────────────────────────╮
│ [CONFLICT] URI                                                       │
│ viking://user/default/memories/entities/bug_root_cause already has a │
│ reindex in progress                                                  │
╰──────────────────────────────────────────────────────────────────────╯
[exit code: 1]
...
**user [peer=github.com-tyvt-skills]**: [queue] (healthy)
+----------------+---------+-------------+-----------+----------+--------+-------+
|     Queue      | Pending | In Progress | Processed | Requeued | Errors | Total |
+----------------+---------+-------------+-----------+----------+--------+-------+
|   Embedding    |   24    |      2      |   1731    |    0     |   0    | 1757  |
|    Semantic    |    0    |      3      |     0     |    0     |   0    |   3   |
|  UserDeletion  |    0    |      0      |     0     |    0     |   0    |   0   |
| ExternalParse  |    0    |      0      |     0     |    0     |   0    |   0   |
|  AddResource   |    0    |      2      |     0     |    0     |   0    |   2   |
|    Reindex     |    0    |      1      |     0     |    0     |   0    |   1   |
|  ContentWrite  |  9067   |      8      |    285    |    0     |   0    | 9360  |
| SessionCommit  |    0    |      2      |   7434    |   7349   |   0    | 7436  |
|  ExternalTask  |    0    |      0      |     0     |    0     |   0    |   0   |
| Semantic-Nodes |  2753   |      8      |    347    |    0     |   0    | 3108  |
|     TOTAL      |  9091   |     18      |   9450    |   7349   |   0    | 18559 |
+----------------+---------+-------------+-----------+----------+--------+-------+

<!-- MEMORY_FIELDS
{
  "event_name": "bug_root_cause子树重索引冲突阻塞",
  "goal": "记录重索引阻塞",
  "summary": "2026-12-10，bug_root_cause 子树 ov reindex 仍返回 [CONFLICT] already has a reindex in progress，extract --wait 与 changed_files_ab 因 busy 未执行；MCP glob 子树仅 17 条（<20），验收未达成；ContentWrite 队列积压约 9067 条。",
  "ranges": "3-7,25-27,46-53",
  "source_extraction_id": "1fb8cc22d25c4422895efede6138eb89",
  "version": 1,
  "memory_type": "events"
}
-->