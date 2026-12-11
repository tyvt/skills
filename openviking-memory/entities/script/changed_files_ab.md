# changed files ab（记录）
`changed_files_ab.py` is an offline A/B script that compares `ov find` baseline retrieval with changed_files path-token reranking when frontmatter filtering is unavailable.

## Location And Anchors
- Main script: `D:/repository/skills/scripts/memory-pipeline/changed_files_ab.py`; report output: `D:/repository/skills/scripts/memory-pipeline/changed_files_ab_report.json`.
- Anchor `data-property`: URI `viking://user/default/memories/entities/bug_root_cause/estate-manage/data-property-2aea534b-bug_root_cause.md`, query `RLockUtil 分布式锁 死锁 redisson`.
- Anchor `delete-id`: URI `viking://user/default/memories/entities/bug_root_cause/删除_ID_不匹配.md`, query `AppropriateTable planDetailId fundPlanDetailId 删除 null`.
- Anchor `zs-table`: URI `viking://user/default/memories/entities/bug_root_cause/-2-0/zhi2-web-admin-666278cd-bug_root_cause.md`, query `zs-table fill-height 表格底部空白`, with per-anchor `find_scope` set to `viking://user/default/memories/entities/`.
- Anchor `decision-range`: URI `viking://user/default/memories/entities/bug_root_cause/-G/zhi1-web-admin-0ae4ef90-bug_root_cause.md`, query `DecisionRangeTable rowSelectable 表决范围`.

## Retrieval And Parsing
- `ov_find(query, limit=12)` runs `ov find <query> -u viking://user/default/memories/entities/ -n <limit>` with a 120-second timeout, parses `viking://.../*.md` URIs from stdout, and de-duplicates them.
- `ov_find` accepts an optional `scope_uri` from each anchor's `find_scope`; the driver calls `ov_find(a["query"], scope_uri=a.get("find_scope"))`.
- `ov_find` joins wrapped long URIs with regex `(viking://user/default/memories/entities/[^\n]*?)\n\s+([^\n\s]+\.md)\b` before extracting URIs; originally it parsed per line and missed wrapped URIs until fixed on 2026-12-10.
- `ov_read_meta(uri)` runs `ov read` with a 60-second timeout, parses frontmatter between YAML delimiters, and returns an empty dict on failure.
- `path_bonus(query, changed_files)` tokenizes both strings with `[a-zA-Z0-9_]{3,}` and returns the maximum overlap ratio between query tokens and any comma-separated changed-files path.

## Rerank Algorithm
- `rerank` computes `sort_key = (i + 1) - bonus * 10`, sorts by `(sort_key, baseline_rank)`, and assigns `rank_rerank`; the weight rose from 4 to 10 by 2026-12-11.
- The report stores per-anchor query, anchor URI, find return code, hit pool size, baseline/rerank anchor ranks, baseline/rerank top5, detail rows, and a summary with `improved`, `worse`, `same`, `anchor_not_in_pool`, and a note that rerank uses `baseline_rank - 10*path_bonus` and `ov find` does not support frontmatter filtering.

## A/B Findings
- An earlier 6-sample A/B showed zs-table class #6->#2 and find 1/4 vs rerank 4/4 (consistent hops 2/4) with anchor_not_in_pool=3; a combined RLockUtil query wrongly hit data-property #1 and expanded zs-table pool to 4 in rerank.
- Separate diagnostic logs reported pool=12 for data-property, zs-table, and decision-range with anchor base#None/rerank#None, while delete-id had pool=12 with base#1/rerank#1.
- changed_files_ab_report.json data-property anchor used query `RLockUtil 分布式锁 死锁 redisson` with find_rc=0, hit_pool_size=12, null baseline/rerank anchor ranks, identical baseline_top5 and rerank_top5 (死代码冗余排查入口import批处理对照, rental_v0_repo, repo_safety_仓库安全, rollup_glibc_wasm, audit_link_fix), and all six detail hits had path_bonus 0.0 with rank_rerank matching baseline rank.
- 于 2026-12-10 A/B runs stayed at improved=0: after reindex same=1 and anchor_not_in_pool=3; after the parsing fix pools were 0 because OpenViking was unreachable; after recovery same=3 (data-property, delete-id, zs-table each base#1/rerank#1) and anchor_not_in_pool=1 (decision-range); improved stays 0 because already-#1 anchors gain no rank and their path_bonus is 0.
- 于 2026-12-11, after adding per-anchor `find_scope` and raising the weight to 10, the report showed improved=0, worse=0, same=3, anchor_not_in_pool=1 with note "rerank sort_key = baseline_rank - 10*path_bonus; ov find 不支持 frontmatter 过滤"; data-property, delete-id and zs-table were each base#1/rerank#1 (zs-table moved from base#None/rerank#None to #1 once scoped to entities/), while decision-range stayed base#None/rerank#None.


<!-- MEMORY_FIELDS
{
  "category": "script",
  "name": "changed_files_ab",
  "source_extraction_id": "6f0e8ea0097041cc8556cc22448343fc",
  "version": 2,
  "memory_type": "entities"
}
-->