# memory pipeline scripts（实体记录）
This entity records the scripts and retrieval findings used by the github.com-tyvt-skills memory pipeline for bug_root_cause extraction, reranking, and A/B evaluation.

## Scripts
- Scripts live under `scripts/memory-pipeline/`: `extract_decisions.py`, `rerank_memories.py`, `changed_files_ab.py`, and `write_memory.py`; `extract_decisions.py` was commit c93b060cf, removed `--wait`, and added bug_root_cause changed_files handling plus `--cat`.
- `rerank_memories.py` and `changed_files_ab.py` were commit 9286d0212; `extract_state.json` and `changed_files_ab_report.json` were not sent.
- The ov CLI path is `C:/Program Files/Python310/Scripts/ov.exe`; `ov memory write` was rejected as unknown, while `ov write <full viking URI> --from-file <temp file>` was the CLI form used.
- `_write_with_retry(uri, tmp, retries=3, delay=2)` writes through `ov ["write", uri, "--from-file", tmp]` without `--wait`, defers `TimeoutExpired` to readback by returning False, treats RuntimeError messages containing `OpenViking API Error` or `timeout` as transient with retries, and raises for non-transient errors or after the final attempt.
- `write_memory.py` is the Phase0 decision-memory writer: it uses the ov CLI rather than memory_store, requires `decision_id`, `source_repo`, `commit_sha`, and `created`, uses prefix `viking://user/default/memories/entities/decisions/`, and rejects bodies under 20 characters or private keys, AWS keys, bearer tokens, password assignments, and internal IPs with `{{ov_privacy:...}}` guidance.

## Rerank Findings
- `rerank_memories.py:279-292` performs automatic find plus grep when pool<4, parses broken URIs, preserves case, and reranks by path plus title; a diagnostic reported `rerank sort_key = baseline_rank - 4*path_bonus`.
- `--fallback-grep` triggers when the top result count is at most 5 and all path_score values are 0.
- `pick_grep_patterns` must not be all lowercase; `RLockUtil` got 0 hits when lowercased.
- An `ov grep` URI in `bug_/root_cause.md` breaks and requires `extract_viking_uris`, which is already used in rerank.
- A diagnostic showed `ov find` did not support frontmatter. Consumer-layer retrieval bypasses hierarchical find; reindex updates the L1 link toward usable native find, small batches plus rerank are used when there are no local keywords or BM25, and `ov find` over all entities loses anchors, so searches should be limited to `bug_root_cause/` or use rerank.

## A/B Findings
- `changed_files_ab.py` A/B testing used 6 samples: zs-table class changed from #6 to #2, and find was 1/4 while rerank was 4/4 in hops 2 and 4.
- `anchor_not_in_pool=3` across entities anchors; the RLockUtil combined query was wrong and mapped to data-property #1; zs-table pool expanded to 4 in rerank.
- `ov overview` on `bug_root_cause/` only listed delete_id_mismatch, grep found new files, subtree find usually yielded 1-2 false matches, and a command with `--uri=viking://` returned count 0.

## Retrieval Anchors
- data-property anchor URI: `viking://user/default/memories/entities/bug_root_cause/estate-manage/data-property-2aea534b-bug_root_cause.md`; query: `RLockUtil 分布式锁 死锁 redisson`.
- delete-id anchor URI: `viking://user/default/memories/entities/bug_root_cause/删除_ID_不匹配.md`; query: `AppropriateTable planDetailId fundPlanDetailId 删除 null`.
- zs-table anchor URI: `viking://user/default/memories/entities/bug_root_cause/-2-0/zhi2-web-admin-666278cd-bug_root_cause.md`; query: `zs-table fill-height 表格底部空白`.
- decision-range anchor URI: `viking://user/default/memories/entities/bug_root_cause/-G/zhi1-web-admin-0ae4ef90-bug_root_cause.md`; query: `DecisionRangeTable rowSelectable 表决范围`.


<!-- MEMORY_FIELDS
{
  "category": "scripts",
  "name": "memory_pipeline_scripts",
  "source_extraction_id": "e8585a898ead4f86ac2dadead4e0dc31",
  "peer_id": "github.com-tyvt-skills",
  "version": 2,
  "memory_type": "entities"
}
-->