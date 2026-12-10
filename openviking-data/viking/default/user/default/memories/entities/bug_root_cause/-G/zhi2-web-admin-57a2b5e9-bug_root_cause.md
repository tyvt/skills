---
decision_id: -G/zhi2-web-admin-57a2b5e9-bug_root_cause
source_repo: 苏住房G/zhi2-web-admin
commit_sha: 57a2b5e95ee9363bfc47678a1cd595094d30a309
created: 2026-11-11
dedup_key: bug_root_cause:5c0a95e67c845fc4
memory_type: bug_root_cause
source_issue: 6435
changed_files: docs/flood/common-errors.md,src/views/flood/inspection/detail.vue
---

# fix(flood): 修复汛前检查汇总表冻结列横向滚动重叠 (bug 6435)



根因：全局 element-ui.scss 将 .el-table/tr 设为 transparent，汇总表不在
.list-card/.zs-table-container 内，固定列层(.el-table__fixed 等)无遮挡底色，
横向滚动时滚动列内容透出并与固定列文字重叠(bug 6435 复现)。

修复：汇总表加 summary-table 类，scoped 深度选择器为固定列层(表头/合计行)
设置白色不透明底色遮住滚动内容，表体置白保持一致；不改动全局透明规则。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->