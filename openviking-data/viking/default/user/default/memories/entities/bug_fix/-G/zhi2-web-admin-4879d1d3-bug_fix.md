---
decision_id: -G/zhi2-web-admin-4879d1d3-bug_fix
source_repo: 苏住房G/zhi2-web-admin
commit_sha: 4879d1d3184c22a19bec3d03c84207e2f081f77e
created: 2026-08-13
dedup_key: bug_fix:c662321d06fa0934
memory_type: bug_fix
---

# fix(zs-dialog): 修复小内容弹窗被撑满视口导致尺寸不稳定



默认 body 使用 flex: 0 1 auto，仅内容超出 92vh 时启用 scrollable 模式滚动。

Co-authored-by: Cursor <cursoragent@cursor.com>

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->