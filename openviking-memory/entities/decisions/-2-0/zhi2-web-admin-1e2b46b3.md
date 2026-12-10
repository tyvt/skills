---
decision_id: -2-0/zhi2-web-admin-1e2b46b3
source_repo: 产品2.0/zhi2-web-admin
commit_sha: 1e2b46b3b6df5ec07077f94b3bc0a557add9098b
created: 2026-01-29
dedup_key: 6a3e07518bd42aa8
---

# refactor(组件): 重构选择对话框为函数式调用



将多个视图中的zs-select-dialog组件调用方式从模板声明式改为函数式调用
统一使用SelectDialog.open方法打开对话框，简化代码结构
移除重复的对话框模板代码，提高可维护性

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->