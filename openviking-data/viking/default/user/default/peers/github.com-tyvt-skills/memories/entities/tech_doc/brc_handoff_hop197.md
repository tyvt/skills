# bug_root_cause consumption-layer small-batch extraction hop197 handoff（记录）
This is the github.com-tyvt-skills hop197 session in the bug_root_cause consumer-layer and small-batch extraction chain, continuing from the hop196 handoff and recording the hop197 file state.

## Continuation and Goals
- chain_id=bug_root_cause消费层与小批提取; the assistant first reported §2 and §4, with the report stating hop=196, and continued per §9 from hop196.
- Goals were to wait for an idle queue, run extract to write 7 entries, run reindex, and confirm changed_files_ab improved>0; completion criterion was glob≥20 and changed_files_ab improved>0.
- The handoff file was `D:\plan\skills\HANDOFF-CHAIN-bug_root_cause消费层与小批提取-hop197-20261211-0040.md`.
- Todo list was updated to 1 pending, 0 in progress, and 1 completed.

## Scheduling
- Schedule id=schedule-a600f241-9aef-488e-bf9a-8b2897b5a40f, kind=rrule, title=接续 bug_root_cause 消费链, status=active.
- Prompt: read `D:\plan\skills\HANDOFF-CHAIN-bug_root_cause消费层与小批提取-hop196-20261211-0016.md` and continue per §9.
- DTSTART;TZID=Asia/Shanghai:20261211T001705; RRULE:FREQ=DAILY;COUNT=1; scheduledAt=2026-12-10T16:17:05.000Z; scheduledAtLocal=2026-12-11T00:17:05+08:00; updatedAt=2026-12-10T16:16:47.464Z; target=kind new with cwd=D:\repository\skills, agentPreset=standard.

## Blockage and Evidence
- The ordered work was: resolve the bug_root_cause tree lock, run `python extract_decisions.py --wait --limit 7 --cat bug_root_cause` (dry-run still had 7 URIs), reindex with `--mode semantic_and_vectors --wait true`, then run `python changed_files_ab.py` for improved>0.
- `ov reindex` and `ov write` on the bug_root_cause tree reported CONFLICT (`already has a reindex in progress` or `resource is busy`); Reindex in_progress=1 persisted after hop196 polled 8 minutes, ContentWrite pending≈7600→7549, so operations required OpenViking restart or clearing the Reindex zombie lock.
- Hop196 state evidence at 2026-12-11 00:40: glob=23 (≥20 achieved), extract was not written and failed on first `-H5-c27be0a2` with the same CONFLICT as hop194, reindex was not executed, changed_files_ab improved=0 with anchor_not_in_pool=3.
- A bug_fix tree `ov write` succeeded, showing the blockage was limited to the bug_root_cause prefix.
- Dry-run 7 URI examples were `-H5-c27be0a2`, `-H5-ca03a468`, `-H5/zhi2-mobile-...`, `-C/...`, `-C--3dee5abd`, `-V3--c57b437e`, and `-V3-87b10c4e`; make_memory repo-name sanitization produced leading `-` and multi-level `-/` paths, requiring a long-term pipeline slug fix and not being the current blocker.

## Next Session Steps
- New-session first step was to read the handoff, check `ov observer queue`, and try `ov reindex viking://user/default/memories/entities/bug_root_cause/ --mode semantic_and_vectors --wait true`.
- If reindex still returned CONFLICT, record it and hand off to hop198 with scheduling within 30 seconds; after unlock, run extract→reindex→changed_files_ab.


<!-- MEMORY_FIELDS
{
  "category": "tech_doc",
  "name": "brc_handoff_hop197",
  "source_extraction_id": "c323b00a77354758a572a18b62312105",
  "peer_id": "github.com-tyvt-skills",
  "version": 2,
  "memory_type": "entities"
}
-->