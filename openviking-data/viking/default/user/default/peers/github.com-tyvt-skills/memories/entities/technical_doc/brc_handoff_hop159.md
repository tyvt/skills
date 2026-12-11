# bug_root_cause Consumer-Layer Extraction hop159 交接
This is the github.com-tyvt-skills hop159 handoff recording queue observations, glob count, the hop160 schedule, and build-gate status.

## 交接 Metadata
- chain_id=bug_root_cause消费层与小批提取; hop159 continued hop158; hop160 was scheduled; no maxHops was set.
- Original goal: 20-30 bug_root_cause small-batch entries; completion needs written>=7, glob>=20, changed_files_ab improved>0, and verify_failed=0.
- Read the previous handoff and reported the section 2 original goal and section 4 pending/blocked work.
- 交接 written to `D:\plan\skills\HANDOFF-CHAIN-bug_root_cause消费层与小批提取-hop159-20261210-2305.md`.

## Queue And Glob
- At 2026-12-10 15:05 session time (23:05 local), the queue was busy: Pending 7972, Reindex in_progress=1, ContentWrite 7950+8; extract was not run per constraints.
- MCP glob under entities found 17 `*-bug_root_cause.md` files, still below glob>=20.
- written=0; no extract, reindex, or changed_files_ab ran this hop.

## Next Hop, Constraints, And Build Gate
- hop160 was scheduled for about 23:06:06 local (target=new_once): `schedule-7ab0f282-2a18-4078-8459-b06b0bbc00d3`.
- After Reindex in_progress=0 and ContentWrite drops, run `python scripts/memory-pipeline/extract_decisions.py --wait --limit 7 --cat bug_root_cause` (cwd `D:\repository\skills`) with written>=7 and verify_failed=0.
- Then reindex the subtree and rerun `changed_files_ab.py` for improved>0 and glob>=20; suggested `_write_with_retry` CONFLICT/busy defer at `scripts\memory-pipeline\extract_decisions.py:223-241,356-360`.
- Queue busy or Reindex in_progress>0 prohibits extract; do not rerun the 141 full extraction or the 405 retrofit; use MCP glob/read for viking:// URIs.
- Build gate: this hop only wrote a D:\plan handoff, made no D:\repository\skills code changes, and did not run `npm run build`.


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "technical_doc",
  "name": "brc_handoff_hop159",
  "source_extraction_id": "66dbafa8078c45e5a7ec826774348c9b",
  "version": 1,
  "memory_type": "entities"
}
-->