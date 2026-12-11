# 摘要
于 2026-12-10, the user directed that a small-scale A/B validation of changed_files retrieval value be done first: use 3-5 representative repositories such as frontend, backend, and config-intensive examples, run the same bug-root-cause query with and without changed_files, compare 5-10 anchors between `ov find` top5 and `rerank_memories.py` top5, and require reindexed native `find` to bring new URIs into top5 while rerank stably raises correct anchors; keep the field if recall is noticeably more relevant, and if the difference is small, re-evaluate the earlier rename-parsing work.
# 2026-12-10 (Thursday) ChatLog:
**user [peer=github.com-tyvt-skills]**: ...extract_decisions.py:449: process_repo("r", Path("r"), False, 20, fresh(), cats_filter=["decision"], pending_uris=p)
extract_decisions.py:452: process_repo("r", Path("r"), False, 20, fresh(), cats_filter=["bug_fix"], pending_uris=p)
extract_decisions.py:455: process_repo("r", Path("r"), False, 20, fresh(), cats_filter=None, pending_uris=p)...
...
**user [peer=github.com-tyvt-skills]**: ...extract_decisions.py:524: if not a.dry_run and pending_uris:
extract_decisions.py:525: failed = verify_written(pending_uris)...


<!-- MEMORY_FIELDS
{
  "event_name": "ab_validation_priority",
  "goal": "Validate changed_files retrieval value",
  "summary": "On 2026-12-10, the user directed that a small-scale A/B validation of changed_files retrieval value be done first: use 3-5 representative repositories such as frontend, backend, and config-intensive examples, run the same bug-root-cause query with and without changed_files, compare 5-10 anchors between `ov find` top5 and `rerank_memories.py` top5, and require reindexed native `find` to bring new URIs into top5 while rerank stably raises correct anchors; keep the field if recall is noticeably more relevant, and if the difference is small, re-evaluate the earlier rename-parsing work.",
  "ranges": "6-8,12",
  "source_extraction_id": "c4fd3e5143f14fa09de87bb9e94f95a1",
  "version": 2,
  "memory_type": "events"
}
-->