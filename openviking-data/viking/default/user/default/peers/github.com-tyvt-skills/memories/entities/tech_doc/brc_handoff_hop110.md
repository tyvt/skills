# bug_root_cause handoff hop110（记录）
This is the github.com-tyvt-skills handoff document for hop110 of the bug_root_cause consumption-layer small-batch extraction chain after a busy queue blocked writes.

## Document Role
- chain_id=bug_root_cause消费层与小批提取; hop=110 handed off to hop=111; no maxHops.
- File path is `D:\plan\skills\HANDOFF-CHAIN-bug_root_cause消费层与小批提取-hop110-20261210-2148.md`; it was created on 2026-12-10.
- The next-session prompt told hop111 to read this handoff, report goals and §4, and proceed after queue relief with extract, reindex, and changed_files_ab.

## 交接 State
- Queue check showed ContentWrite pending=8308/in_progress=8, Reindex in_progress=1, TOTAL pending=8323/in_progress=16, errors=0, and glob=23; extract was not run because the queue remained busy.
- Only handoff documentation was written; no production-code edit or build was performed in this session.
- hop111 was scheduled with id=schedule-4a9327e3-40a5-4c7e-ada2-73a00bdcfe37, DTSTART=2026-12-10T21:48:50 Asia/Shanghai, RRULE:FREQ=DAILY;COUNT=1, target=new_once.

## Constraints and Anchors
- Workspace is `D:\repository\skills`; extract working directory is `D:\repository\skills\scripts\memory-pipeline`.
- File anchors are `scripts/memory-pipeline/extract_decisions.py:223-241`, `scripts/memory-pipeline/extract_decisions.py:356-360`, `scripts/memory-pipeline/changed_files_ab.py`, and `ov.exe=C:\Program Files\Python310\Scripts\ov.exe`.
- Key constraints: use MCP glob/search/read under `entities/bug_root_cause`, not shell `cat` on viking URIs; do not repeatedly write the same URI while queue is busy; do not rerun 141-repo full extraction or 405-decision retrofit.


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "tech_doc",
  "name": "brc_handoff_hop110",
  "source_extraction_id": "3a9dc30bf5a34f6290c06bb23ef820d8",
  "version": 1,
  "memory_type": "entities"
}
-->