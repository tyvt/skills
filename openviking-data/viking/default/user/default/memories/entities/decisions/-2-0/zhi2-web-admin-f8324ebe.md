---
decision_id: -2-0/zhi2-web-admin-f8324ebe
source_repo: 产品2.0/zhi2-web-admin
commit_sha: f8324ebe11d01758b1c70751fc958abb5c444bb0
created: 2026-01-22
dedup_key: aabbc71e9c0c7c5b
---

# refactor(zs-table): 重构表格高度计算逻辑并添加自动高度功能



移除旧的表格高度计算方式，改为更精确的计算方法
添加 autoHeight 属性支持自动高度
优化表格性能，减少不必要的计算
添加 rowClassName 方法支持行选中样式

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->