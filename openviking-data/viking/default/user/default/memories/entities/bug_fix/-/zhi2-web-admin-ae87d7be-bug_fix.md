---
decision_id: -/zhi2-web-admin-ae87d7be-bug_fix
source_repo: 淮安物管/zhi2-web-admin
commit_sha: ae87d7becc9bf01851c80f5e31b6fc395b78bf06
created: 2026-01-27
dedup_key: bug_fix:c02fc04ba6567981
memory_type: bug_fix
---

# fix: 修复表格列宽及计算逻辑，优化错误提示和路由跳转



- 修复多个表格列宽设置问题
- 修正表格合计计算逻辑，使用calculation工具替代mathjs
- 添加路由跳转前的ID存在性检查及错误提示
- 优化弹窗布局及操作按钮显示条件
- 统一使用getRouterPathByFilePath工具方法

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->