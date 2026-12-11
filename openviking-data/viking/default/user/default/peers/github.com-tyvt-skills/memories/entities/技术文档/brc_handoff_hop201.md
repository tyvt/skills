# bug_root_cause Consumption and Small-Batch Extraction hop201 交接
github.com-tyvt-skills continued from the hop200 cost handoff; the directory-level admin_reindex was still queued and changed_files_ab was unchanged, so no new writes occurred.

## Inherited Goal and Completion Criteria
- chain_id=bug_root_cause消费层与小批提取 (bug_root_cause consumption layer and small-batch extraction); hop=200 handoff read at hop201.
- §2 original goal: 7 bug_root_cause writes + glob≥20 + changed_files_ab improved>0.
- §1 reason: chained schedule hop200; directory-level admin_reindex repeatedly stuck at stage=queued (lock handoff: token_unavailable / path_busy).
- §5 completion: glob≥20 and improved>0.

## Completed at hop200
- MCP glob `**/*bug_root_cause*.md` @ entities reached 24 files; extract at hop199 had written=7.
- Queue cleanup: stopped service, cancelled zombie tasks 7fef9c2f / 17979f98 / 04aebe5f via task JSON, batch-cancelled pending content_write, and deleted bug_root_cause ovlock in both data roots (D:\repository\skills\openviking-data and %USERPROFILE%\.openviking\data).

## Constraints and Next Steps
- Get admin_reindex to completed (bug_root_cause directory or single-file vectors_only), then rerun scripts/memory-pipeline/changed_files_ab.py for improved>0.
- If queued recurs, check server.log for "[Reindex] Failed to release cancelled lock handoff"; do not push more pending content_write.
- §8: no naked `ov task cancel` (ROOT permission denied); edit _system/tasks/default/<id>.json only after stopping service; clearing only openviking-data ovlock is insufficient, clear ~/.openviking/data too.
- §9 first step: read the handoff, run ov task list, then changed_files_ab.py once reindex completes.

## hop201 Execution State
- OpenViking healthy; admin_reindex task 25cf1ec0 for viking://user/default/memories/entities/bug_root_cause stayed running/queued (about 384s); several single-file reindex tasks failed with "Failed to enqueue reindex processing".
- changed_files_ab: improved=0, worse=0, same=1, anchor_not_in_pool=3; delete-id base#1/rerank#1; data-property, zs-table, decision-range absent from pool=12.
- ov reindex supports --mode vectors_only|semantic_and_vectors, --wait, --force, --sudo; an earlier server.log lookup returned no log, but a later lookup showed token_unavailable failures: "[Reindex] Failed to release cancelled lock handoff" at 2026-12-11 01:08/01:23/01:30/01:35 CST, "[ContentWrite] Failed to release orphaned lock handoff" at 01:34/01:36, and ResourceBusyError on -H5-c27be0a2-bug_root_cause.md.
- Anchors: scripts/memory-pipeline/changed_files_ab.py (sort_key=baseline_rank-4*path_bonus; ov find lacks frontmatter filtering) and dual data-root _system/tasks/default/ JSON.
- Plan gate and review: 编排器-gate required a todo plan before editing changed_files_ab.py (project-wide first-disk-change rule); todos became 3 pending/1 in progress, D:\plan\skills\hop201-changed-files-ab-scope.md was created, and hop201-plan-review.json returned verdict=pass/score=78/p0_count=0 with P1 advice to cd into the script directory, confirm 25cf1ec0 reaches completed/failed, and verify anchor_not_in_pool==0 with 4 anchors.
- Lock clearing: the assistant chose the hop200 procedure (stop service, cancel zombie 25cf1ec0 JSON, delete ovlock in both data roots, restart) and found .exact.ovlock.bug_root_cause.cdd59f408479c797 under C:\Users\Administrator\.openviking\data.

<!-- MEMORY_FIELDS
{
  "category": "技术文档",
  "name": "brc_handoff_hop201",
  "source_extraction_id": "76f01a5386be46beaf9093bcefce2ed4",
  "peer_id": "github.com-tyvt-skills",
  "version": 2,
  "memory_type": "entities"
}
-->