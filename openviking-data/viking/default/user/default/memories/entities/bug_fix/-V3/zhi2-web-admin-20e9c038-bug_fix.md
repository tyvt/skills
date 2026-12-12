---
decision_id: -V3/zhi2-web-admin-20e9c038-bug_fix
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: 20e9c03876c747440792f8445213e1d77f320c78
created: 2026-11-09
dedup_key: bug_fix:b50f69e207c3dd60
memory_type: bug_fix
---

# fix: 选择合同版本弹窗改用公共 SelectDialog 组件



- 替换 hand-rolled zs-dialog + zs-table + zs-pagination + keyword-search，
  统一使用公共 zs-select-dialog（SelectDialog），修复弹窗样式不一致问题
- 通过 $attrs/$listeners 保持父组件 @set / :visible.sync 接线不变
- 选中后透传整行并自动关闭弹窗（原弹窗选中即关窗，父组件不负责关窗）

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->