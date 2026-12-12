---
decision_id: -/zhi2-web-admin-4847da86-bug_fix
source_repo: 江阴公共收益/zhi2-web-admin
commit_sha: 4847da86e57b83399c7d7502ed4000e4bcb9b783
created: 2026-02-26
dedup_key: bug_fix:e8be96adfb44f67e
memory_type: bug_fix
---

# fix(zs-table): 修复行选中样式判断逻辑，支持无rowKey情况



当rowKey未定义时，使用JSON.stringify比较行对象内容来判断是否选中，确保无rowKey时也能正确显示选中样式

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->