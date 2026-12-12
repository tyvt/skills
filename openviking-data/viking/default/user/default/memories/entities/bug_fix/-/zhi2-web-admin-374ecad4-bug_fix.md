---
decision_id: -/zhi2-web-admin-374ecad4-bug_fix
source_repo: 门户/zhi2-web-admin
commit_sha: 374ecad42838f04002f8529e5ae370ded2b3c7d3
created: 2026-09-24
dedup_key: bug_fix:28d2d4d8090e6ac2
memory_type: bug_fix
---

# fix: align v2 API gateway prefix with /api/v2.0



Restore upload and legacy tree calls on OpenResty by syncing sign base URL, portal dept listTreeSelect rewrite, and removing hardcoded /v2.0 paths.

Co-authored-by: Cursor <cursoragent@cursor.com>

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->