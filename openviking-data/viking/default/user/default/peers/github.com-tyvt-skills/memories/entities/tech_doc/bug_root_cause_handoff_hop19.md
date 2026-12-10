# bug_root_cause 交接 Chain Hop 19
This is the latest handoff state of the bug_root_cause consumption-layer and small-batch extraction chain as of 2026-12-10.

## Chain Metadata
- chain_id=bug_root_cause消费层与小批提取; progressed from hop17 through hop19, with hop20 to be scheduled if the reindex remains busy.
- Original goal: 20-30 bug_root_cause entries in small batches with a background reindex per batch; fallback-grep on by default; full/retrofit work shelved.
- Completion criteria: 7 bug_root_cause writes, MCP glob subtree count ≥20, and rerunning find vs rerank with find improvement.

## Current State
- The subtree reindex is still busy: on 2026-12-10 `ov reindex viking://user/default/memories/entities/bug_root_cause/` returned [CONFLICT] already has a reindex in progress, blocking non-dry-run writes.
- `ov reindex bug_root_cause/` failed with [INVALID_URI] because the URI must start with `viking://`.
- MCP glob subtree shows 17 `*bug_root_cause*.md` files, below the ≥20 target; hop17's earlier count of 23 was superseded by this round's glob.
- `extract --dry-run --cat bug_root_cause --limit 7` reported summary written=7, but no writes were persisted to the database.
- changed_files_ab and build were not executed; acceptance criteria were not met.

## Pending Writes
- The 7 dry-run-ready URIs sit under `viking://user/default/memories/entities/bug_root_cause/`: `-H5-c27be0a2`, `-H5-ca03a468`, `-H5/zhi2-mobile-admin-h5-c-unlimited-43cac42c`, `-C/zhi2-mobile-shimin-1ffe880b`.
- Remaining URIs: `-C--3dee5abd` (issue=6457), `-V3--c57b437e`, `-V3-87b10c4e` (all suffixed `-bug_root_cause.md`); same list as the hop15 handoff card.

## Constraints and Next Steps
- Reindex period forbids non-dry-run writes to the subtree; if still busy, schedule hop20 within ≤30s using the session-handoff skill.
- If no CONFLICT remains, run `extract_decisions.py --cat bug_root_cause --limit 7 --wait`, then subtree reindex, then `changed_files_ab.py`.
- Pitfall: `ov task list --task-type reindex` can be empty while the subtree is still busy; treat the reindex CONFLICT as the authority.
- Pitfall: task-watchdog has no `-Workdir`; file anchors are `scripts/memory-pipeline/extract_decisions.py`, `changed_files_ab.py`, and `.task-state/extract-brc-hop18.log`.


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "tech_doc",
  "name": "bug_root_cause_handoff_hop19",
  "source_extraction_id": "beb0a9760f194183a312186b500942fd",
  "version": 1,
  "memory_type": "entities"
}
-->