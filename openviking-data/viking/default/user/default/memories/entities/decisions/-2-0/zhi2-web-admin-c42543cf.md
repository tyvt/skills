---
decision_id: -2-0/zhi2-web-admin-c42543cf
source_repo: 产品2.0/zhi2-web-admin
commit_sha: c42543cf483cdff2b3590bf4b4115f56908a9845
created: 2026-01-14
dedup_key: cdabb25315408bc0
---

# refactor(代码生成): 重构导入表功能，使用通用选择对话框替代独立组件



删除独立的importTable.vue组件，改为使用zs-select-dialog通用组件实现表选择功能
将表查询和导入逻辑整合到主组件中，简化代码结构

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->