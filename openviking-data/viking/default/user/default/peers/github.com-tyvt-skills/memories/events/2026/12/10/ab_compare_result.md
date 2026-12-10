# 摘要
On 2026-12-10, the four-anchor changed_files_ab.py comparison reported improved 0, worse 0, same 1, and anchor_not_in_pool 3; the delete-id anchor stayed at baseline rank 1 and rerank rank 1, and the note said rerank used sort_key = baseline_rank - 4*path_bonus because ov find did not support frontmatter filtering.
# 2026-12-10 (Thursday) ChatLog:
**user [peer=github.com-tyvt-skills]**: {"improved": 0, "worse": 0, "same": 1, "anchor_not_in_pool": 3, "note": "rerank sort_key = baseline_rank - 4*path_bonus; ov find ��֧�� frontmatter ����"}
[data-property] pool=12 anchor base#None rerank#None
[delete-id] pool=12 anchor base#1 rerank#1
[zs-table] pool=12 anchor base#None rerank#None
[decision-range] pool=12 anchor base#None rerank#None

<!-- MEMORY_FIELDS
{
  "event_name": "ab_compare_result",
  "goal": "Record A/B result",
  "summary": "On 2026-12-10, the four-anchor changed_files_ab.py comparison reported improved 0, worse 0, same 1, and anchor_not_in_pool 3; the delete-id anchor stayed at baseline rank 1 and rerank rank 1, and the note said rerank used sort_key = baseline_rank - 4*path_bonus because ov find did not support frontmatter filtering.",
  "ranges": "136-138",
  "source_extraction_id": "42e1814582e74a54ae10bac5d841d934",
  "version": 1,
  "memory_type": "events"
}
-->