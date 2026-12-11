# bug_root_cause consumer-layer hop87 handoff（记录）
This is the github.com-tyvt-skills hop87 handoff document for the bug_root_cause consumer-layer and small-batch extraction chain, created on 2026-12-10.

## 交接 Metadata
- chain_id=bug_root_cause消费层与小批提取; hop=87 continued hop86; hop88 was scheduled; no maxHops was set.
- Original goal remained 20–30 bug_root_cause small batches; completion required 7 writes, glob>=20, and improved find with verify_failed=0 and changed_files_ab improved>0.
- File anchors were `scripts/memory-pipeline/extract_decisions.py:223-241`, `scripts/memory-pipeline/extract_decisions.py:356-360`, `scripts/memory-pipeline/changed_files_ab.py`, `ov.exe=C:\Program Files\Python310\Scripts\ov.exe`, and workspace `D:\repository\skills`.
- The new-session step was to read the handoff, report sections 2 and 4, run extract→reindex→changed_files_ab if the queue was free, or write the next handoff and schedule a next hop within <=30 seconds if still busy.

## Queue and Glob
- ov observer queue at about 2026-12-10 21:16 CST showed ContentWrite pending=8467/in_progress=8, Reindex in_progress=1, Semantic-Nodes pending=2527/in_progress=8, and TOTAL pending=8491.
- MCP glob under entities found 17 `/*bug_root_cause*.md` files (<20).
- Compared with hop86, ContentWrite pending fell from 8498 to 8491, but Reindex remained in_progress=1, so the idle threshold was not met.

## Outcomes
- The session read the hop86 handoff, reported sections 2 and 4, checked queue and glob, and did not run extract, reindex, or changed_files_ab because the queue was busy.
- written=0 because no extract ran; improved was untested; reindex was not newly started.
- Build was not executed because there were no workspace source-code changes, only D:/plan handoff documents.
- The queue-gate observation and the later 21:17 recheck were recorded as separate events.

## Pending Work and Constraints
- After queue mitigation, run `python scripts/memory-pipeline/extract_decisions.py --wait --limit 7 --cat bug_root_cause`, requiring written>=7 and verify_failed=0.
- After reindex becomes idle, run subtree reindex, confirm glob>=20, and run `changed_files_ab.py` requiring improved>0.
- Suggested fix: `_write_with_retry` should defer on CONFLICT/busy and avoid bumping state when commit fails.
- Queue busy means do not repeatedly write the same URI.
- Use MCP glob/search/read under entities for bug_root_cause, not shell cat on viking URIs; do not rerun 141 full extraction or 405 retrofit.


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "tech_doc",
  "name": "brc_handoff_hop87",
  "source_extraction_id": "30af45b454254b0d9ebac535f3fc913c",
  "version": 1,
  "memory_type": "entities"
}
-->