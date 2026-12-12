---
decision_id: -2-0/zhi2-web-admin-3fa72530-bug_fix
source_repo: 园区物管2.0/zhi2-web-admin
commit_sha: 3fa72530141c0e5fba68df57a01a4207eccde0f8
created: 2025-12-31
dedup_key: bug_fix:cce3beb0b61a3615
memory_type: bug_fix
---

# fix(zs-table): 优化表格高度计算逻辑，添加防抖和防重入机制



添加节流处理防止频繁触发resize事件
引入isCalculating状态防止计算函数重入
仅在高度实际变化时更新布局，避免无限循环

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->