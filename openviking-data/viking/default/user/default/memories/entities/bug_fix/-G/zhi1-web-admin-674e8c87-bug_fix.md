---
decision_id: -G/zhi1-web-admin-674e8c87-bug_fix
source_repo: 太仓G/zhi1-web-admin
commit_sha: 674e8c87549f16128cb9c415bd68e82b88bb3ca6
created: 2026-08-14
dedup_key: bug_fix:4fca268edcf844cd
memory_type: bug_fix
---

# fix(redChongRecord): 修复冲红明细删除时 invRedId 未拼接到路径的问题



选中字段误用 invRangId 且调用了批量删除接口，导致请求 URL 缺少 ID 返回 404。

Co-authored-by: Cursor <cursoragent@cursor.com>

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->