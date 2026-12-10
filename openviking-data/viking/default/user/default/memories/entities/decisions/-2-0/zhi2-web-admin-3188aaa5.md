---
decision_id: -2-0/zhi2-web-admin-3188aaa5
source_repo: 产品2.0/zhi2-web-admin
commit_sha: 3188aaa599d44a132da52be8aded64705d6329c2
created: 2026-08-05
dedup_key: c28f996d2de78d9a
---

# fix: 行政区划 dictFormatter 回显改用全量区划数据



默认区划过滤导致 regionOptions 未命中时无法展示名称，回退到 fullRegionFormatter 并确保加载 allAreas。

Co-authored-by: Cursor <cursoragent@cursor.com>

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->