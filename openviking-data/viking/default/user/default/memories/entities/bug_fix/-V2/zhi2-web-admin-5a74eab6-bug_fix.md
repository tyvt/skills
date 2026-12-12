---
decision_id: -V2/zhi2-web-admin-5a74eab6-bug_fix
source_repo: 无锡锡山V2/zhi2-web-admin
commit_sha: 5a74eab619050104d72735a22546a47991ed363f
created: 2026-07-20
dedup_key: bug_fix:4889fe160ce89dd5
memory_type: bug_fix
---

# fix: 移除报事报修工单列表重复渲染的表格区域



合并 develop/v2.6.1 时误保留了重复的 tabs、表格和分页组件，导致列表展示两次。

Co-authored-by: Cursor <cursoragent@cursor.com>

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->