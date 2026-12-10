# 摘要
# Summary
On 2026-12-10, an `ov reindex viking://user/default/memories/entities/bug_root_cause/ --mode semantic_and_vectors --wait false` attempt returned CONFLICT because that URI already had a reindex in progress.
# 2026-12-10 (Thursday) ChatLog:
**user [peer=github.com-tyvt-skills]**: started background job pwsh-a0a453b0155c4381
**user [peer=github.com-tyvt-skills]**: ov reindex viking://user/default/memories/entities/bug_root_cause/ --mode semantic_and_vectors --wait false

╭─ OpenViking API Error ───────────────────────────────────────────────╮
│ [CONFLICT] URI                                                       │
│ viking://user/default/memories/entities/bug_root_cause already has a │
│ reindex in progress                                                  │
╰──────────────────────────────────────────────────────────────────────╯
[exit code: 1]


（保留英文技术项。）

<!-- MEMORY_FIELDS
{
  "event_name": "reindex_conflict",
  "goal": "Record reindex conflict",
  "summary": "On 2026-12-10, an `ov reindex viking://user/default/memories/entities/bug_root_cause/ --mode semantic_and_vectors --wait false` attempt returned CONFLICT because that URI already had a reindex in progress.",
  "ranges": "98-102",
  "source_extraction_id": "0ca3b7d830ca469e8720e51bf5b85c13",
  "version": 1,
  "memory_type": "events"
}
-->