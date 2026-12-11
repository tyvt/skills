# Bug Root Cause Consumption Chain（记录）
The bug_root_cause consumption-layer small-batch extraction chain is a github.com-tyvt-skills handoff chain for validating changed_files value and exposing OpenViking retrieval-chain problems.

## Goal And Acceptance
- `chain_id=bug_root_cause消费层与小批提取`, hop=1, maxHops=10 were recorded in the 2026-12-10 hop1 handoff; completion means unfinished items 1–3 are done with acceptance met, or termination is reported at hop≥10.
- Original goal: first run small-scale A/B validation of `changed_files`, then expose OpenViking retrieval-chain problems after the conclusion is reliable.
- The user prioritized consumption-side rerank into main and required 20–30 `bug_root_cause` records in small batches, with background subtree reindex after each batch and no `--wait`; `--fallback-grep` is on by default.
- Full 141-repo processing and 405-decision retrofit remain postponed until rerank hit rate is stable and native `find` after reindex puts new URIs in top5.
- New-session first step: read section 5 chain metadata, report the goal plus section 4 unfinished work without repeating section 3, and continue while unfinished and hop<10.

## Current Status
- The handoff was triggered on 2026-12-10 because equivalent session cost was 1.01M, above the 1.00M mid tier; five streamlining items were confirmed: commit scripts, small batch plus reindex, async reindex, `--fallback-grep`, and postponing full/retrofit work.
- At the original handoff, small-batch extraction to 20–30 records, reindex batching, and formal find-top5 acceptance had not run; about 6 records already had `changed_files`.
- At hop198, the `bug_root_cause` tree has `isLocked=true` and count=1; extract/reindex still return CONFLICT, glob=23 (≥20 met), dry-run 7 URIs are ready, `bug_fix` is writable but `bug_root_cause` is not, and changed_files_ab improved=0.
- Observer queue was busy with ContentWrite pending≈7509, Reindex in_progress=1, and TOTAL pending≈7531; the lock persisted across a controlled restart with /health ok; OpenViking v0.5.5 at http://127.0.0.1:1933 is Connected (Healthy) with 0 errors and pending≈7526.
- Earlier hop197 noted Reindex in_progress=1 for 8min without clearing and ContentWrite pending≈7600→7549; ops intervention to restart OpenViking or clear the reindex zombie lock is needed.

## Constraints And Pitfalls
- Consumption-side rerank bypasses layered retrieval; reindex refreshing L1 is tied to the small batch as the route to native `find`; keywords/BM25 locally are unavailable.
- After each batch, run `ov reindex viking://user/default/memories/entities/bug_root_cause/ --mode semantic_and_vectors --wait false`, check L1 growth with `ov overview`, and do not block on completion; log stderr because embedding/Ollama fluctuation may slow or fail reindex.
- Small extraction must choose multiple repository types such as frontend, backend, and config-heavy repos, use `--cat bug_root_cause --limit`, and keep `verify_written` at 0; acceptance requires 5–10 anchor queries comparing bare `ov find` top5 with `rerank_memories.py` top5, with new URIs in top5 and rerank consistently raising correct anchors.
- Do not rerun the 141-repo full extraction or the 405-decision retrofit in this session; the ≤10-files rule is deferred; `extract_state.json` must not be committed or deleted; minor `rerank_memories.py` logic changes may go in a later commit.
- `pick_grep_patterns` must not be all lowercase because RLockUtil then gets zero hits; do not retry configured `--dry-run` or hung slow `ov search` embedding.

## Anchors And Progress
- Workspace root is `D:\repository\skills`; plans and handoffs are under `D:\plan\skills`; hop1 handoff is `D:\plan\skills\HANDOFF-CHAIN-bug_root_cause消费层与小批提取-hop1-20261210-1726.md`; prior extraction handoff is `D:\plan\skills\HANDOFF-CHAIN-提取管道去假超时与根因信号-hop1-20261210-1638.md`.
- File anchors: `scripts/memory-pipeline/rerank_memories.py`, `changed_files_ab.py`, and `extract_decisions.py` (already in main); rerank and A/B scripts were the new consumer-side tools.
- In hop2, `extract_decisions.py` was inspected narrowly; `discover()` expands submodules first, supports `--only <name|group/name>`, excludes worktree/ignore directories; 141 repositories were discovered, including estate-manage modules and zhi2-web-admin.
- In hop2 dry runs, estate-manage/zhi2-evaluation, data-property, and v3/data-property produced no candidates; zhi2-web-admin produced one `bug_root_cause` candidate (`zhi2-web-admin-c2c645d8`, sha `c2c645d8`) with 18 repos, 12 written, 2 skipped; next step was real writes for the zhi2-web-admin group and subtree inspection.


<!-- MEMORY_FIELDS
{
  "category": "workflows",
  "name": "root_cause_chain",
  "source_extraction_id": "5e2a7e1141fb45dd9760cb9e57f4f3a7",
  "peer_id": "github.com-tyvt-skills",
  "version": 2,
  "memory_type": "entities"
}
-->