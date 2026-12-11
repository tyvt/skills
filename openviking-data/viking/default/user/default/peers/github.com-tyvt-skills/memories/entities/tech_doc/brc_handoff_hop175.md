# bug_root_cause消费层与小批提取 hop175 Handoff
This is the github.com-tyvt-skills hop175 session for the bug_root_cause consumer-layer and small-batch extraction chain, continuing from the hop174 handoff on 2026-12-10.

## Handoff Metadata
- chain_id=bug_root_cause消费层与小批提取; hop=175; this session continues from hop174.
- Handoff file read: `D:\plan\skills\HANDOFF-CHAIN-bug_root_cause消费层与小批提取-hop174-20261210-2331.md`; new-session first step was to report goals and §4.
- Goals: after the queue becomes idle, run extract to write 7 entries, then reindex and confirm changed_files_ab improved>0.
- Completion criteria: a small batch of 20-30 bug_root_cause entries; extract writes >=7, verify_failed=0, glob>=20, changed_files_ab improved>0.

## Reported Status and Open Work
- §4 unfinished: wait for Reindex in_progress=0 and ContentWrite to drop significantly, then run `python scripts/memory-pipeline/extract_decisions.py --wait --limit 7 --cat bug_root_cause`.
- Then run reindex and `changed_files_ab.py`; glob must reach >=20.
- Suggested improvement: make `_write_with_retry` defer on CONFLICT/busy (`extract_decisions.py:223-241`, `:356-360`).
- Hop174 facts (about 23:31 CST): Pending=7842, In progress=16; Reindex still running at 1, ContentWrite pending=7826, so extract was forbidden.
- Hop174 bug_root_cause subtree glob was about 18 `.md` files (<20).

## Scheduling and Build
- Schedule id=schedule-ba3f80fc-fcd3-49db-98aa-7e2ac29fc19a, kind=rrule, status=active, title=接续 bug_root_cause消费层与小批提取 hop175.
- DTSTART;TZID=Asia/Shanghai:20261210T233200; RRULE:FREQ=DAILY;COUNT=1; scheduledAt=2026-12-10T15:32:00.000Z; scheduledAtLocal=2026-12-10T23:32:00+08:00; updatedAt=2026-12-10T15:31:47.645Z.
- target=new with cwd=D:\repository\skills, agentPreset=standard; opened a new session at local 23:32:00.
- Build baseline: hop174 only wrote under D:\plan\, made no changes to D:\repository\skills code, and did not run build.


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "tech_doc",
  "name": "brc_handoff_hop175",
  "source_extraction_id": "be1ed7fa55bc402b9398bb40c0f5bf64",
  "version": 1,
  "memory_type": "entities"
}
-->