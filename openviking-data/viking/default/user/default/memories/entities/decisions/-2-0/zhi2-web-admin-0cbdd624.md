---
decision_id: -2-0/zhi2-web-admin-0cbdd624
source_repo: 产品2.0/zhi2-web-admin
commit_sha: 0cbdd624a00f1df36b2833fefbc8e0ce7e267d9b
created: 2026-02-03
dedup_key: a9596924bd544235
---

# refactor: 优化store访问方式并重构对话框组件创建逻辑



- 将直接访问this.$store改为通过导入的store模块访问
- 重构zs-select-dialog组件创建逻辑，使用全局instance替代Vue构造函数
- 移除不必要的$attrs和$listeners绑定

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->