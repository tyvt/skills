---
decision_id: -G/zhi2-web-admin-f0741522-bug_fix
source_repo: 无锡市区G/zhi2-web-admin
commit_sha: f07415222dcc087aae2d19318cec9997a4ea30b4
created: 2026-07-22
dedup_key: bug_fix:427fd1048a12c8a5
memory_type: bug_fix
---

# fix: 移除表格列宽限制以启用自适应列宽



在多个表格组件中，移除了列的固定宽度设置，允许 zs-table-column 根据内容自动计算列宽，提升了表格的灵活性和可读性。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->