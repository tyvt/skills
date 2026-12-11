# bug_root_cause consumer-layer small-batch extraction hop157 handoff（记录）
This is the github.com-tyvt-skills handoff recording hop157 queue observations, glob count, deferred extraction, and the hop158 continuation.

## Metadata And Goal
- chain_id=bug_root_cause消费层与小批提取; hop=157 followed hop156; hop=158 is next; maxHops is not set.
- Original goal: 20-30 bug_root_cause small-batch items; completion requires 7 writes, glob>=20, changed_files_ab improved>0, and verify_failed=0.
- Judged the queue busy and did not run extract, reindex, or changed_files_ab; no production code changed.
- Wrote handoff `D:\plan\skills\HANDOFF-CHAIN-bug_root_cause消费层与小批提取-hop157-20261210-2302.md`.

## Queue Evidence
- ov status: Pending=7987, In progress=18; ContentWrite pending about 7962; Reindex in_progress=1.
- MCP glob bug_root_cause returned 19 nodes (hop156 was 18), still below the >=20 threshold.
- Because the queue was not idle, extract was forbidden and not attempted; written and improved were not measured.

## Pending Work
- After the queue is idle (Reindex in_progress=0), run `python scripts/memory-pipeline/extract_decisions.py --wait --limit 7 --cat bug_root_cause` requiring written>=7 and verify_failed=0.
- Then reindex `viking://user/default/memories/entities/bug_root_cause/` and rerun `changed_files_ab.py` requiring improved>0.
- Suggested hardening: `_write_with_retry` CONFLICT/busy defer at `scripts/memory-pipeline/extract_decisions.py:223-241,356-360`.

## Scheduling And Anchors
- hop158 scheduled as `schedule-654d76e3-…` at about 23:03:30 local, target=new_once.
- The hop158 session first reads the hop157 handoff; if the queue is still busy it writes another handoff, otherwise it runs extract -> reindex -> A/B.
- File anchors: `scripts/memory-pipeline/extract_decisions.py`, `scripts/memory-pipeline/changed_files_ab.py`; workspace `D:\repository\skills`.


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "technical_doc",
  "name": "brc_handoff_hop157",
  "source_extraction_id": "e68d72db57b64ee5b281898217466a1d",
  "version": 1,
  "memory_type": "entities"
}
-->