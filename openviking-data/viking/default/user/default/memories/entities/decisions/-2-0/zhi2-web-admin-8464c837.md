---
decision_id: -2-0/zhi2-web-admin-8464c837
source_repo: 产品2.0/zhi2-web-admin
commit_sha: 8464c837db39b2e9a51fa035a4b22b561ab28921
created: 2026-02-04
dedup_key: 3ebe2ae4a0ce4a01
---

# refactor(zs-select-dialog): 替换组件为函数式调用方式



重构所有使用zs-select-dialog组件的页面，改为使用新的函数式调用方式。移除了原有的组件模板和状态管理代码，改为通过SelectDialog.open方法打开对话框。统一了对话框的调用方式，简化了代码结构。

主要变更：
- 移除所有zs-select-dialog组件模板
- 引入SelectDialog函数式组件
- 统一对话框调用方式
- 优化状态管理逻辑

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->