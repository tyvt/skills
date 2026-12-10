---
decision_id: -2-0/zhi2-web-admin-79b7d2e7
source_repo: 产品2.0/zhi2-web-admin
commit_sha: 79b7d2e747cd5c502269aa7cdbdd6410b08accb9
created: 2026-01-26
dedup_key: 87c64cfbc817eead
---

# refactor(DecisionRangeTable): 移除无用代码并统一房屋选中状态处理



重构多个DecisionRangeTable组件，移除未使用的状态显示和样式代码，统一房屋选中状态处理逻辑
将房屋选中状态检查从严格相等(===)改为宽松相等(==)
移除BuildingTable组件中未使用的props传递

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->