# 摘要
于 2026-12-10, an `ov reindex viking://user/default/memories/entities/bug_root_cause/ --mode semantic_and_vectors` attempt failed with `[CONFLICT] URI ... already has a reindex in progress` (exit code 1), so the bug_root_cause subtree reindex remained blocked.
# 2026-12-10 (Thursday) ChatLog:
**user [peer=github.com-tyvt-skills]**: ...ov reindex viking://user/default/memories/entities/bug_root_cause/ --mode semantic_and_vectors

╭─ OpenViking API Error ───────────────────────────────────────────────╮
│ [CONFLICT] URI                                                       │
│ viking://user/default/memories/entities/bug_root_cause already has a │
│ reindex in progress                                                  │
╰──────────────────────────────────────────────────────────────────────╯
[exit code: 1]


<!-- MEMORY_FIELDS
{
  "event_name": "brc_reindex_conflict",
  "goal": "record reindex failure",
  "summary": "On 2026-12-10, an `ov reindex viking://user/default/memories/entities/bug_root_cause/ --mode semantic_and_vectors` attempt failed with `[CONFLICT] URI ... already has a reindex in progress` (exit code 1), so the bug_root_cause subtree reindex remained blocked.",
  "ranges": "49-51",
  "source_extraction_id": "c323b00a77354758a572a18b62312105",
  "version": 1,
  "memory_type": "events"
}
-->