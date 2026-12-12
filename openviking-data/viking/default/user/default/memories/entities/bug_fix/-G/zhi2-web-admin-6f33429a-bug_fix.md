---
decision_id: -G/zhi2-web-admin-6f33429a-bug_fix
source_repo: 苏住房G/zhi2-web-admin
commit_sha: 6f33429afa41815488e0942b16af0124a9485635
created: 2026-08-10
dedup_key: bug_fix:cf1667a56f7f7c2f
memory_type: bug_fix
---

# fix(rectificationNotice): 修复整改通知书详情页返回跳转错误



多详情子路由（detail0/detail1/detailA）返回时仅去掉业务 ID 会停留在无效中间路径，导致提示页面未授权或不存在。

Co-authored-by: Cursor <cursoragent@cursor.com>

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->