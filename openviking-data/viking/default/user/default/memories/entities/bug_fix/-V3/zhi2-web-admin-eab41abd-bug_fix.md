---
decision_id: -V3/zhi2-web-admin-eab41abd-bug_fix
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: eab41abd7e7eb03a75d6837618cd58cc5ad99a2b
created: 2026-11-03
dedup_key: bug_fix:3f7be00f88ac3fbb
memory_type: bug_fix
source_issue: 6084
---

# fix(bug6084): 选择开户网点弹窗启用 table-scroll，总条数与翻页固定在一屏显示



- BranchOneDialog 新增 tableScroll 属性（默认 false，不影响其他调用方），透传给 zs-select-dialog
- openUnionBankBranchSelect 支持 tableScroll 选项
- 监管账户开户（agreement/account、regulatoryAccountNew）选择开户网点时启用 tableScroll，
  表格在弹窗内部滚动，分页与总条数固定可见，符合期望的一屏展示

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->