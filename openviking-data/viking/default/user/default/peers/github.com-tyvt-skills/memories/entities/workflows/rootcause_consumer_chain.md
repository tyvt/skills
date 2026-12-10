# Bug Root Cause Consumer Chain（记录）


# Bug Root Cause Consumer Chain
The `bug_root_cause消费层与小批提取` chain writes small batches of root-cause memories, validates consumer retrieval, and coordinates reindex locks.

## Identity And Goal
- `chain_id=bug_root_cause消费层与小批提取`; handoff hop=3 for the 2026-12-10 session, with the continuing probe labeled hop4.
- Original goal: write 20-30 small `bug_root_cause` batches, launch a background reindex after each batch, and keep `--fallback-grep` enabled by default.
- Full and retrofit work is postponed; the consumer layer `rerank_memories.py` has been merged to main.
- Completion requires seven entries to be written, glob count at least 20, a repeated find-versus-rerank validation, and evidence that find improves.

## Workflow Rules
- If the subtree is unlocked, run `extract_decisions.py --cat bug_root_cause --limit 7` with `verify_failed=0`, then reindex `viking://user/default/memories/entities/bug_root_cause/` with `--mode semantic_and_vectors --wait false`.
- After writing, recheck glob and rerun find/rerank; the target is for the new URI to enter the top five in find.
- If the subtree remains busy, inspect `ov task list` and reindex status, record stderr, schedule a short-interval continuation, and do not write production code.
- Do not call `extract_decisions` repeatedly while the lock is unclear; do not 提交 `extract_state.json`, because the seven entries are unwritten and state has not advanced.

## Locations And Anchors
- Workspace: `D:\repository\skills`; prior handoff: `HANDOFF-CHAIN-bug_root_cause消费层与小批提取-hop2-20261210-1746.md`.
- Script anchors: `scripts/memory-pipeline/extract_decisions.py`, `rerank_memories.py`, and `changed_files_ab.py`.
- Forbidden: the 141-repository full run and the 405 retrofit; do not poll for eight minutes on pending items during a lock.
- `ov overview` lags behind glob, and reindex locks the entire `bug_root_cause/` subtree.


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "workflows",
  "name": "rootcause_consumer_chain",
  "source_extraction_id": "dcb8fa0b6b8042968028f6322cb50683",
  "version": 1,
  "memory_type": "entities"
}
-->