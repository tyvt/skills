---
decision_id: -2-0/zhi2-web-admin-85169207
source_repo: 产品2.0/zhi2-web-admin
commit_sha: 85169207c0a4a191c21f4422414b841cfcc4570b
created: 2026-02-24
dedup_key: cd635fe97f560f3a
---

# refactor(views): 移除重复的序号列并统一表格样式



移除多个视图组件中重复定义的序号列，改为统一使用zs-table-column组件添加序号列
调整propertyBid视图的表格列宽，优化页面显示效果
将credit/assessment/search视图的容器类名从sub-container改为list-container

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->