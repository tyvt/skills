---
decision_id: -/zhi2-web-admin-dc5df073-bug_fix
source_repo: 宜兴公共收益/zhi2-web-admin
commit_sha: dc5df07347673e290850a954dfa665603a1f3b52
created: 2026-03-24
dedup_key: bug_fix:8295d077bdc66874
memory_type: bug_fix
---

# * 修复金额列显示格式，0值统一显示为0.00



  新增 zs-table-column 的 autoAmount 显式金额标记，并为多个金额表格列补充该配置，解决账户余额等字段为 0
  时未按金额格式显示的问题。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->