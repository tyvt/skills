---
decision_id: -2-0/zhi2-web-admin-45706b4e
source_repo: 产品2.0/zhi2-web-admin
commit_sha: 45706b4edeb5edc775d807853c1ff1f2e03907bd
created: 2025-12-31
dedup_key: 94e08191e22f8655
---

# refactor(zs-table): 移除不必要的ResizeObserver并优化高度计算逻辑



移除未使用的ResizeObserver相关代码，改为在数据变化时触发表格高度计算。简化了组件逻辑，避免不必要的性能开销。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->