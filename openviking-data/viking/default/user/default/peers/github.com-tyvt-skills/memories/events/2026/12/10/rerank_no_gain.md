# 摘要
于 2026-12-10, `changed_files_ab` reported `improved=0`, `worse=0`, `same=1`, and `anchor_not_in_pool=3`; all four queries had pool=12, the delete-id anchor was baseline/rerank #1, and the data-property, zs-table, and decision-range anchors were absent. The note said rerank used `baseline_rank - 4*path_bonus` and `ov find` does not support frontmatter filtering, so improved>0 remained unmet.
# 2026-12-10 (Thursday) ChatLog:
**user [peer=github.com-tyvt-skills]**: ...- glob：24（≥20）。
- reindex：task 7fef9c2f-2b73-44d8-907b-5921b88ab18e（running/queued）。
- changed_files_ab：improved=0（anchor_not_in_pool=3）。...
...
**user [peer=github.com-tyvt-skills]**: {"improved": 0, "worse": 0, "same": 1, "anchor_not_in_pool": 3, "note": "rerank sort_key = baseline_rank - 4*path_bonus; ov find ��֧�� frontmatter ����"}
[data-property] pool=12 anchor base#None rerank#None
[delete-id] pool=12 anchor base#1 rerank#1
[zs-table] pool=12 anchor base#None rerank#None
[decision-range] pool=12 anchor base#None rerank#None


<!-- MEMORY_FIELDS
{
  "event_name": "rerank_no_gain",
  "goal": "Record rerank result",
  "summary": "On 2026-12-10, `changed_files_ab` reported `improved=0`, `worse=0`, `same=1`, and `anchor_not_in_pool=3`; all four queries had pool=12, the delete-id anchor was baseline/rerank #1, and the data-property, zs-table, and decision-range anchors were absent. The note said rerank used `baseline_rank - 4*path_bonus` and `ov find` does not support frontmatter filtering, so improved>0 remained unmet.",
  "ranges": "5,66-68",
  "source_extraction_id": "2266463229434e2e88e7ca8d83c09d57",
  "version": 1,
  "memory_type": "events"
}
-->