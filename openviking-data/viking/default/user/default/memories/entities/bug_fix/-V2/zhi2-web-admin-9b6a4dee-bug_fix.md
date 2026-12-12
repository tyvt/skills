---
decision_id: -V2/zhi2-web-admin-9b6a4dee-bug_fix
source_repo: 无锡锡山V2/zhi2-web-admin
commit_sha: 9b6a4dee50ebc1d0d85570c926a05a77719fa9cf
created: 2026-07-27
dedup_key: bug_fix:c8e1904d8e50e613
memory_type: bug_fix
---

# fix: 物业合同保存时 outsourceState 转为逗号拼接字符串



选择无外包时前端误传数组导致后端参数类型不匹配，提交前统一格式化为字符串。

Co-authored-by: Cursor <cursoragent@cursor.com>

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->