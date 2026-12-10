---
decision_id: -2-0/zhi2-web-admin-9f5eee7c
source_repo: 产品2.0/zhi2-web-admin
commit_sha: 9f5eee7c9003db68eb3efec98468fe4deb9e5ed5
created: 2025-12-25
dedup_key: 655be3c5208fb323
---

# refactor(Headline): 使用 isExpanded 替代 value 控制展开状态



重构组件内部状态管理，将直接使用 prop value 改为内部状态 isExpanded，并通过 watch 同步 prop 变化

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->