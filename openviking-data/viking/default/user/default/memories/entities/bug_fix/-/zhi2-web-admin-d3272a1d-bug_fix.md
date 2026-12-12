---
decision_id: -/zhi2-web-admin-d3272a1d-bug_fix
source_repo: 宜兴公共收益/zhi2-web-admin
commit_sha: d3272a1d6052859cdf85e1c9fee8f7d3e87379e5
created: 2025-12-15
dedup_key: bug_fix:248ee411fc8fb605
memory_type: bug_fix
---

# fix(消息组件): 修复按钮默认类型并优化表格容器样式



- 为所有zs-button添加native-type="button"防止表单意外提交
- 移除rangeTable.vue中多余的.table-container样式，简化布局结构

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->