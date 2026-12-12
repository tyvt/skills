---
decision_id: -2-0/zhi2-web-admin-e007c5d0-bug_fix
source_repo: 园区物管2.0/zhi2-web-admin
commit_sha: e007c5d00fb66aa4a4ba13d2fd9f040a3d8c25de
created: 2025-12-30
dedup_key: bug_fix:f5f62d386de6f71d
memory_type: bug_fix
---

# fix(zs-table): 修复表格行高计算和样式合并问题



合并外部row-style与内部样式，确保行高样式优先级
修复空数据时显示行数最小为1的计算问题

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->