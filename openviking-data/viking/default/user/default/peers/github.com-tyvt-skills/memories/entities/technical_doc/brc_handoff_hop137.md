# bug_root_cause consumer-layer small-batch extraction hop137 handoff（记录）
This is the github.com-tyvt-skills handoff recording hop137 queue observations, deferred extraction, and the hop138 continuation.

## Metadata And Goal
- chain_id=bug_root_cause消费层与小批提取; hop=137 followed hop136; hop=138 is next; maxHops is not set.
- Original goal: 20-30 bug_root_cause small-batch items; completion requires 7 writes, glob>=20, improved find, verify_failed=0, and changed_files_ab improved>0.
- Read hop136 and reported §2/§4; judged the queue busy and did not run extract, reindex, or changed_files_ab.
- Wrote hop137 and scheduled hop138.

## Queue Evidence
- At 2026-12-10 hop137, ov status showed Pending=8121 and In progress=18.
- `ov observer queue`: ContentWrite pending=8101/in_progress=8; Reindex in_progress=1; Semantic-Nodes pending=2410/in_progress=8.
- MCP glob bug_root_cause returned 23 nodes, unchanged from hop136; glob>=20 was met.
- Queue busy / Reindex in_progress>0 meant extract was not attempted; ov reindex and extract_decisions.py were not retried.

## Pending Work
- After ContentWrite pending drops and Reindex in_progress=0, run `python scripts/memory-pipeline/extract_decisions.py --wait --limit 7 --cat bug_root_cause` with written>=7 and verify_failed=0.
- After reindex is idle, reindex `viking://user/default/memories/entities/bug_root_cause/` and rerun `changed_files_ab.py` with improved>0.
- Suggested hardening: `_write_with_retry` CONFLICT/busy defer at `scripts/memory-pipeline/extract_decisions.py:223-241,356-360`.
- Validation: written=0 for the chain so far; MCP glob=23; improved untested; reindex not newly started; build not executed because this hop only observed and wrote a handoff.

## Constraints And Anchors
- Check observer/ov status before extract; queue busy or Reindex in_progress>0 prohibits extract; do not rerun the 141 full extraction or 405-decision retrofit.
- Use MCP glob/read for viking:// URIs; do not treat them as local paths with ov glob.
- File anchors: `scripts/memory-pipeline/extract_decisions.py` and `scripts/memory-pipeline/changed_files_ab.py`; workspace `D:\repository\skills`.
- New session first: read handoff and report §2/§4; if idle run extract -> reindex -> changed_files_ab, otherwise write hop138 and schedule the next hop within 30 seconds.


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "technical_doc",
  "name": "brc_handoff_hop137",
  "source_extraction_id": "bbbbaf82e8ad4bdb846aadda54314e4c",
  "version": 1,
  "memory_type": "entities"
}
-->