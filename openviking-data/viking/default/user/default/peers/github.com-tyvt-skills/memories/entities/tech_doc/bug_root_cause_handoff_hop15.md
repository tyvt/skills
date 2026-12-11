# HANDOFF-CHAIN bug_root_cause消费层与小批提取 hop15
This is the ninth-section chained handoff document for hop15 of the bug_root_cause consumer-layer and small-batch extraction task; the chain was in schedule-continuation state and acceptance had not been achieved.

## Chain Metadata
- Path: `D:/plan/skills/HANDOFF-CHAIN-bug_root_cause消费层与小批提取-hop15-20261210-1841.md`; chain_id=bug_root_cause消费层与小批提取; hop=15.
- Completion criteria: 7 bug_root_cause writes, MCP glob subtree node count >=20, and a find-vs-rerank rerun with find improvement.
- Workspace: `D:/repository/skills`; file anchors: `scripts/memory-pipeline/extract_decisions.py` and `changed_files_ab.py`; predecessor: hop14 handoff document.

## Hop15 State
- MCP glob subtree showed 23 nodes, meeting the >=20 target; probe `_probe-hop15.md` still returned resource is busy.
- The first pending URI returned NOT_FOUND; ov task list showed no reindex row and many content_write pending items.
- changed_files_ab was not rerun because the lock was uncleared; build was not run on the OpenViking chain; acceptance remained unmet.

## Pending Work
- Write the 7 bug_root_cause entries from hop13: `-H5-c27be0a2`, `-H5-ca03a468`, `-H5/zhi2-mobile-admin-h5-c-unlimited-43cac42c`, `-C/zhi2-mobile-shimin-1ffe880b`, `-C--3dee5abd`, `-V3--c57b437e`, `-V3-87b10c4e`.
- After unlock, run `extract_decisions.py --cat bug_root_cause --limit 7 --wait` and reindex the subtree.
- After writes, rerun `changed_files_ab.py` with four anchors for find vs rerank and confirm find improvement.
- The next session should read sections 2/4 and report hop=16; if the probe remains busy, schedule hop17 within <=30 seconds.

## Constraints
- Non-dry-run extract is forbidden until the lock is cleared; reindex creates a subtree write lock.
- fallback-grep is enabled by default; full run and retrofit work are shelved.

<!-- MEMORY_FIELDS
{
  "category": "tech_doc",
  "name": "bug_root_cause_handoff_hop15",
  "source_extraction_id": "4ac5210158db4a6cb4ff289fe70f1f67",
  "peer_id": "github.com-tyvt-skills",
  "version": 2,
  "memory_type": "entities"
}
-->