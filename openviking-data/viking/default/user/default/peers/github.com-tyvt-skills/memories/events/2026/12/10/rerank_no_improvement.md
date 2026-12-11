# 摘要
于 2026-12-10 at hop50, `changed_files_ab.py` was run for the bug_root_cause A/B evaluation and returned improved=0, worse=0, same=1, anchor_not_in_pool=3; the delete-id anchor stayed at baseline rank #1 and rerank rank #1 in a pool of 12, while data-property, zs-table, and decision-range anchors were not in the pool, so no find improvement was achieved. The rerank sort_key is baseline_rank minus 4*path_bonus, and ov find does not support frontmatter filtering.
# 2026-12-10 (Thursday) ChatLog:
**user [peer=github.com-tyvt-skills]**: {"improved": 0, "worse": 0, "same": 1, "anchor_not_in_pool": 3, "note": "rerank sort_key = baseline_rank - 4*path_bonus; ov find ��֧�� frontmatter ����"}
[data-property] pool=12 anchor base#None rerank#None
[delete-id] pool=12 anchor base#1 rerank#1
[zs-table] pool=12 anchor base#None rerank#None
[decision-range] pool=12 anchor base#None rerank#None


<!-- MEMORY_FIELDS
{
  "event_name": "rerank_no_improvement",
  "goal": "Record A/B test result",
  "summary": "On 2026-12-10 at hop50, `changed_files_ab.py` was run for the bug_root_cause A/B evaluation and returned improved=0, worse=0, same=1, anchor_not_in_pool=3; the delete-id anchor stayed at baseline rank #1 and rerank rank #1 in a pool of 12, while data-property, zs-table, and decision-range anchors were not in the pool, so no find improvement was achieved. The rerank sort_key is baseline_rank minus 4*path_bonus, and ov find does not support frontmatter filtering.",
  "ranges": "157-159",
  "source_extraction_id": "61f2539755a648678263ecb31a288e3e",
  "version": 1,
  "memory_type": "events"
}
-->