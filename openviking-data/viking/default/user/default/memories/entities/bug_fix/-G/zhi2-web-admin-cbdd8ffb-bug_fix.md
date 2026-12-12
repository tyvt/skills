---
decision_id: -G/zhi2-web-admin-cbdd8ffb-bug_fix
source_repo: 惠山二期G/zhi2-web-admin
commit_sha: cbdd8ffbeb801c56deb7a2cb170f93b3f0970931
created: 2026-10-23
dedup_key: bug_fix:5297b458e392e336
memory_type: bug_fix
---

# fix(表格): 表格横向/纵向滚动条默认显示，无需悬停



全局样式将滚动条滑块默认设为透明，导致表格底部横向滚动条不可见，
新增 .el-table__body-wrapper / .el-table__fixed-body-wrapper 规则使其始终显示。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->