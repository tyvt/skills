---
decision_id: -2-0/zhi2-web-admin-138bcba5-bug_fix
source_repo: 产品2.0/zhi2-web-admin
commit_sha: 138bcba57f2b920e599c978f6fd7a9b58602a467
created: 2026-08-17
dedup_key: bug_fix:a3f010b6532415bb
memory_type: bug_fix
---

# fix: 待办任务通过 busCode 匹配用户菜单路由跳转



避免菜单 path 调整后，数据库中存储的旧 path 导致待办处理页无法打开。

Co-authored-by: Cursor <cursoragent@cursor.com>

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->