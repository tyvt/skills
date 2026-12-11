# changed files ab.py（实体记录）
Offline A/B script that compares `ov find` baseline retrieval with changed_files path-token weighted reranking when frontmatter filtering is unavailable.

## Purpose And Anchors
- Imports json, re, subprocess, sys, and `pathlib.Path`.
- Anchor `data-property` uses URI `viking://user/default/memories/entities/bug_root_cause/estate-manage/data-property-2aea534b-bug_root_cause.md` and query "RLockUtil 分布式锁 死锁 redisson".
- Anchor `delete-id` uses URI `viking://user/default/memories/entities/bug_root_cause/删除_ID_不匹配.md` and query "AppropriateTable planDetailId fundPlanDetailId 删除 null".
- Anchor `zs-table` uses URI `viking://user/default/memories/entities/bug_root_cause/-2-0/zhi2-web-admin-666278cd-bug_root_cause.md` and query "zs-table fill-height 表格底部空白".
- Anchor `decision-range` uses URI `viking://user/default/memories/entities/bug_root_cause/-G/zhi1-web-admin-0ae4ef90-bug_root_cause.md` and query "DecisionRangeTable rowSelectable 表决范围".

## Retrieval
- `ov_find(query, limit=12)` runs `ov find <query> -u viking://user/default/memories/entities/ -n <limit>`.
- It calls `subprocess.run` with capture_output=True, text=True, encoding="utf-8", errors="replace", and timeout=120.
- It parses stdout lines containing `viking://user/default/memories/entities/` with regex `(viking://user/default/memories/entities/[^\s]+\.md)` to collect entity URIs; wrapped long URIs are rejoined with regex `(viking://user/default/memories/entities/[^\n]*?)\n\s+([^\n\s]+\.md)\b` before extraction.
- By 2026-12-11, `ov_find` accepts an optional `scope_uri` from each anchor's `find_scope` (the zs-table anchor uses `viking://user/default/memories/entities/`), and `rerank` uses `sort_key = (i + 1) - bonus * 10` (weight raised from 4).

<!-- MEMORY_FIELDS
{
  "category": "scripts",
  "name": "changed_files_ab_py",
  "source_extraction_id": "6f0e8ea0097041cc8556cc22448343fc",
  "peer_id": "github.com-tyvt-skills",
  "version": 2,
  "memory_type": "entities"
}
-->