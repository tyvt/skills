---
decision_id: -2-0/zhi2-web-admin-128ae5fe
source_repo: 产品2.0/zhi2-web-admin
commit_sha: 128ae5feca247f1da260a22c71905e06b4bae6f5
created: 2026-03-02
dedup_key: ce91b753aad5e587
---

# refactor(budget): 修改费用自定义类型表格组件的事件处理



- 将 FeeCustomTypeDialog 组件的 @refresh 事件回调从 getList 方法改为 refresh 方法
- 优化组件间的事件传递机制，提高代码可维护性

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->