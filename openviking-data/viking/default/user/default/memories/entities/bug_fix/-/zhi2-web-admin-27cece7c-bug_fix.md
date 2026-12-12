---
decision_id: -/zhi2-web-admin-27cece7c-bug_fix
source_repo: 园区公共收益/zhi2-web-admin
commit_sha: 27cece7ceb3efb59ca9b7762ee5957fcd55427e2
created: 2026-08-11
dedup_key: bug_fix:7d3ecccaf61b11c0
memory_type: bug_fix
---

# fix(user): 修复强制改密弹窗被 GetInfo 覆盖的问题



统一解析 isUpdatePwd 字段来源，并通过 sessionStorage 在刷新后保持强制改密状态。

Co-authored-by: Cursor <cursoragent@cursor.com>

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->