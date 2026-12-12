---
decision_id: -V3/zhi2-web-admin-0d306c0f-bug_fix
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: 0d306c0f9d21ddc9c454758025b150e2f7f1659c
created: 2026-11-05
dedup_key: bug_fix:bb058674b56cb827
memory_type: bug_fix
source_issue: 6246
---

# fix(bug6246): zs-dialog 弹窗内部滚动条常驻占位，消除下拉展开收起时宽度抖动



弹窗内部（表格/表单）在展开下拉、切换内容等时机会临时出现/消失纵向滚动条，
原生 8~17px 滚动条一旦出现即挤压内容宽度，表现为「弹窗内部宽度抖动」。

修复：.el-dialog__body 固定 overflow-y:auto 并加 scrollbar-gutter:stable，
.dialog-left/.dialog-right/.form-box 等内部滚动容器同样加 scrollbar-gutter:stable，
让滚动条位常驻、内容盒宽度恒定，从根本上消除该类抖动（全局作用于所有 zs-dialog）。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->