# bug_root_cause handoff hop176（记录）
This is the github.com-tyvt-skills handoff record for hop176 of the bug_root_cause consumption-layer small-batch extraction chain, where the queue stayed busy and no extract was run.

## Continuation and Queue State
- chain_id=bug_root_cause消费层与小批提取; this session continued from hop175, read its handoff, and reported the §2 goals and §4 unfinished items first.
- `ov status` (2026-12-10 about 23:34-23:36 CST): Pending=7829→7817, In progress=17, Errors=0; queue healthy, retrieval 833 queries/5.5% zero-result rate, filesystem 3 mounts/14.5M ops.
- `ov observer queue`: Reindex pending=0/in_progress=1; ContentWrite pending=7810→7800/in_progress=8; Semantic-Nodes pending=2293→2291/in_progress=8; TOTAL pending=7828→7817/in_progress=17.
- The hop175 handoff reported MCP glob on `viking://user/default/memories/entities/` with `**/*bug_root_cause*` = 18 `.md` entity files.
- Reindex in_progress=1 and ContentWrite pending approximately 7800 kept the queue busy, so extract was forbidden this session.

## Goals and Constraints
- Completion criteria unchanged: 7 writes + glob≥20 + find improvement (verify_failed=0; changed_files_ab improved>0).
- Constraints: run observer before extract; a busy queue forbids extract; use MCP glob for entity enumeration rather than shell `ov glob` on viking URIs.
- File anchors: `scripts/memory-pipeline/extract_decisions.py:223-241`, `:356-360`, and `scripts/memory-pipeline/changed_files_ab.py`; workspace `D:\repository\skills`.
- Verification: written=0; glob=18; improved untested; extract not run because Reindex was still in_progress.

## 交接 and Next Steps
- With the queue still busy, the assistant began writing the hop176 handoff document and scheduling the next hop within 30 seconds.
- New-session first step: read the handoff and report §2/§4; only when the queue is idle (Reindex in_progress=0, ContentWrite writable) run `python scripts/memory-pipeline/extract_decisions.py --wait --limit 7 --cat bug_root_cause`, then reindex and changed_files_ab; if still busy, write the next hop.


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "tech_doc",
  "name": "brc_handoff_hop176",
  "source_extraction_id": "9756f034f0bd4995aba78b2cc2aa3f99",
  "version": 1,
  "memory_type": "entities"
}
-->