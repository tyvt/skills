# 摘要
于 2026-12-10 around hop39, the ov observer queue was healthy but ContentWrite had 8876 pending and 8 in progress, Reindex had 1 in progress, and TOTAL had 8893 pending and 17 in progress; `ov reindex viking://user/default/memories/entities/bug_root_cause/ --mode semantic_and_vectors --wait false` returned CONFLICT because the URI already had a reindex in progress, so extract was not run.
# 2026-12-10 (Thursday) ChatLog:
**user [peer=github.com-tyvt-skills]**: [queue] (healthy)
+----------------+---------+-------------+-----------+----------+--------+-------+
|     Queue      | Pending | In Progress | Processed | Requeued | Errors | Total |
+----------------+---------+-------------+-----------+----------+--------+-------+
|   Embedding    |   17    |      2      |   2412    |    0     |   0    | 2431  |
|    Semantic    |    0    |      3      |     0     |    0     |   0    |   3   |
|  UserDeletion  |    0    |      0      |     0     |    0     |   0    |   0   |
| ExternalParse  |    0    |      0      |     0     |    0     |   0    |   0   |
|  AddResource   |    0    |      2      |     0     |    0     |   0    |   2   |
|    Reindex     |    0    |      1      |     0     |    0     |   0    |   1   |
|  ContentWrite  |  8876   |      8      |    526    |    0     |   0    | 9410  |
| SessionCommit  |    0    |      1      |   7449    |   7349   |   0    | 7450  |
|  ExternalTask  |    0    |      0      |     0     |    0     |   0    |   0   |
| Semantic-Nodes |  2670   |      8      |    430    |    0     |   0    | 3108  |
|     TOTAL      |  8893   |     17      |   10387   |   7349   |   0    | 19297 |
+----------------+---------+-------------+-----------+----------+--------+-------+
---
ov reindex viking://user/default/memories/entities/bug_root_cause/ --mode semantic_and_vectors --wait false

╭─ OpenViking API Error ───────────────────────────────────────────────╮
│ [CONFLICT] URI                                                       │
│ viking://user/default/memories/entities/bug_root_cause already has a │
│ reindex in progress                                                  │
╰──────────────────────────────────────────────────────────────────────╯
---
task_id                               task_type       status     created_at          updated_at          processing_seconds  resource_id                                                                                                                    meta                stage      result                                                                                                                                                                                                                                                            created_at_iso                    updated_at_iso...
...
**assistant [peer=github.com-tyvt-skills]**: ContentWrite 仍约 8876，reindex 仍为 CONFLICT；按交接约束暂不跑 `extract --wait`。正在用 MCP 核对 glob 数量并评估是否排 hop40。


<!-- MEMORY_FIELDS
{
  "event_name": "reindex_conflict_probe",
  "goal": "Record reindex conflict state",
  "summary": "On 2026-12-10 around hop39, the ov observer queue was healthy but ContentWrite had 8876 pending and 8 in progress, Reindex had 1 in progress, and TOTAL had 8893 pending and 17 in progress; `ov reindex viking://user/default/memories/entities/bug_root_cause/ --mode semantic_and_vectors --wait false` returned CONFLICT because the URI already had a reindex in progress, so extract was not run.",
  "ranges": "53-64,78",
  "source_extraction_id": "4ac5210158db4a6cb4ff289fe70f1f67",
  "version": 1,
  "memory_type": "events"
}
-->