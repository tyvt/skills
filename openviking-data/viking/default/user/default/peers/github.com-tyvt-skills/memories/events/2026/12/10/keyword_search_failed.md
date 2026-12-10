# 摘要
# Summary
On 2026-12-10, running ov search RLockUtil --search-type keywords under viking://user/default/memories/entities/bug_root_cause/ returned INVALID_ARGUMENT because keyword search is not supported by the configured vector backend or full-text indexing is not enabled for the content field.
# 2026-12-10 (Thursday) ChatLog:
**user [peer=github.com-tyvt-skills]**: === keywords ===
cmd: ov search --uri=viking://user/default/memories/entities/bug_root_cause/ -n 10 --search-type keywords "RLockUtil"
ov search RLockUtil --search-type keywords -u viking://user/default/memories/entities/bug_root_cause/ -n 10

╭─ OpenViking API Error ───────────────────────────────────────────────╮
│ [INVALID_ARGUMENT] Keyword search is not supported by the configured │
│ vector backend, or full-text indexing is not enabled for the content │
│ field.                                                               │
╰──────────────────────────────────────────────────────────────────────╯
=== find estate-manage ===...


（保留英文技术项。）

<!-- MEMORY_FIELDS
{
  "event_name": "keyword_search_failed",
  "goal": "record search limitation",
  "summary": "On 2026-12-10, running ov search RLockUtil --search-type keywords under viking://user/default/memories/entities/bug_root_cause/ returned INVALID_ARGUMENT because keyword search is not supported by the configured vector backend or full-text indexing is not enabled for the content field.",
  "ranges": "92-96",
  "source_extraction_id": "7aa52e073fbd4aa68ed58d66be018390",
  "version": 1,
  "memory_type": "events"
}
-->