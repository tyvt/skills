---
decision_id: -/zhi2-web-admin-39b37dde-config
source_repo: 淮安物管/zhi2-web-admin
commit_sha: 39b37dde562b618f66e507a2f249477d15815ead
created: 2026-01-26
dedup_key: config:c15bbdaeea9a7750
memory_type: config
---

# refactor: 移除表格列的function属性并统一使用@setData事件



- 移除zs-table-column的function属性，统一使用@setData事件处理选择逻辑
- 调整element-ui样式，为单选表格添加圆形复选框样式
- 添加husky和lint-staged配置，在提交前自动执行eslint检查

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->