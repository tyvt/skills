# bug_root_cause consumer-layer small-batch extraction hop175 handoff（记录）
This is the github.com-tyvt-skills handoff recording hop175 queue observations, glob count, deferred extraction, and the hop176 continuation.

## Metadata And Goal
- chain_id=bug_root_cause消费层与小批提取; hop=175 continued hop174; hop=176 is next; maxHops is not set.
- Original goal: 20-30 bug_root_cause small-batch items; completion requires 7 writes (verify_failed=0), glob>=20, and changed_files_ab improved>0.
- Read the hop175 handoff sections 2/4 and reported the original goal and incomplete work; judged the queue still busy and did not run extract, reindex, or changed_files_ab.
- Wrote handoff `D:\plan\skills\HANDOFF-CHAIN-bug_root_cause消费层与小批提取-hop175-20261210-2334.md` and scheduled hop176.

## Queue Evidence
- ov status at 2026-12-10 hop175: Pending=7829, In progress=17; Reindex in_progress=1; ContentWrite pending=7810.
- MCP glob bug_root_cause returned 18 nodes, still below the >=20 threshold.
- Because the queue was still busy, extract was not attempted; written=0 and improved was untested.

## Pending Work And Scheduling
- After the queue is idle (Reindex in_progress=0 and ContentWrite clearly lower), run `python scripts/memory-pipeline/extract_decisions.py --wait --limit 7 --cat bug_root_cause` requiring written>=7 and verify_failed=0.
- Then reindex `viking://user/default/memories/entities/bug_root_cause/` and rerun `changed_files_ab.py` requiring improved>0.
- Suggested hardening: `_write_with_retry` should defer on CONFLICT/busy at `scripts/memory-pipeline/extract_decisions.py:223-241,356-360`.
- hop176 was scheduled as `schedule-73d48ccd-…` at about 23:34:18 local to read the hop175 handoff and continue; workspace `D:\repository\skills`.


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "technical_doc",
  "name": "brc_handoff_hop175",
  "source_extraction_id": "74dba94056a34b9cb51b43e20e05391a",
  "version": 1,
  "memory_type": "entities"
}
-->