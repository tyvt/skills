# bug_root_cause consumer-layer small-batch extraction hop155 handoff（记录）
This is the github.com-tyvt-skills hop155 handoff document for the bug_root_cause consumer-layer and small-batch extraction chain, recording queue status, glob check, blocked execution, and continuation to hop156.

## 交接 Metadata
- chain_id=bug_root_cause消费层与小批提取; hop=155; next hop=156; maxHops is not set.
- 交接 file written: `D:\plan\skills\HANDOFF-CHAIN-bug_root_cause消费层与小批提取-hop155-20261210-2258.md`.
- Completion criteria: after the queue is idle, small-batch extract 7 bug_root_cause items, reindex, then changed_files_ab improved>0 and glob>=20.
- Cumulative target: 7 writes with verify_failed=0.

## Queue And Validation
- At 2026-12-10 22:58 CST, ov status: Pending=7996, In progress=18, Errors=0.
- observer queue: ContentWrite pending=7974/in_progress=8; Reindex in_progress=1 (not idle, extract forbidden); Semantic-Nodes pending=2356/in_progress=8.
- MCP glob `bug_root_cause/**/*.md` returned 18 files, below the glob>=20 threshold.
- extract_decisions.py, subtree reindex, and changed_files_ab.py were not executed because the queue was still busy.

## Next Steps And Session Actions
- After Reindex in_progress=0 and ContentWrite pending drops significantly, run `python scripts/memory-pipeline/extract_decisions.py --wait --limit 7 --cat bug_root_cause` in `D:\repository\skills`.
- After idle, rerun subtree reindex and changed_files_ab.py with improved>0 and glob>=20; optionally add CONFLICT/busy defer to `_write_with_retry` at `scripts/memory-pipeline/extract_decisions.py:223-241,356-360`.
- Constraint: do not run extract while the queue is busy or Reindex in_progress>0.
- Session actions: updated todo to 0 pending/0 in progress/1 completed; wrote the hop155 handoff; scheduled hop156 as `schedule-38bedaf7-…` at 2026-12-10 23:00:05 +08:00 with target=new_once.


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "technical_doc",
  "name": "brc_handoff_hop155",
  "source_extraction_id": "f332e420c35d4fe6adb882e779d5026f",
  "version": 1,
  "memory_type": "entities"
}
-->