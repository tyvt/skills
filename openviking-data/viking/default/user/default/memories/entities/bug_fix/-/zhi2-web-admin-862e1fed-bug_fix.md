---
decision_id: -/zhi2-web-admin-862e1fed-bug_fix
source_repo: 淮安物管/zhi2-web-admin
commit_sha: 862e1fed1f5d8806b784a9a4726d5501d3abe626
created: 2026-01-23
dedup_key: bug_fix:dfb02553ed603cbf
memory_type: bug_fix
---

# fix: 根据结果状态动态显示按钮文本为"查看结果"或"结果维护"



修改多处视图文件中的按钮文本显示逻辑，当form.result存在时显示"查看结果"，否则显示"结果维护"，提升用户体验

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->