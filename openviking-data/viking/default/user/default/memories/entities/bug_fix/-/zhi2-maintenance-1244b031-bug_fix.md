---
decision_id: -/zhi2-maintenance-1244b031-bug_fix
source_repo: 苏住房后端/zhi2-maintenance
commit_sha: 1244b0314a2167f0ccf16b73980f5fa40c6aabc1
created: 2026-02-05
dedup_key: bug_fix:3476a3a8b23fc7ff
memory_type: bug_fix
---

# feat(fee): 添加成本金额字段并优化费用分摊逻辑



- 在 FeeCustomTypeGrpObj 中新增 costAmount 字段用于存储成本金额
- 修改服务实现类中的费用分摊计算逻辑，统一使用 costAmount 替代 contractAmount
- 更新决算金额修改方法，初始化默认参数包括动用金额、不动用金额和分摊方式
- 修复费用明细验证逻辑，确保金额验证基于正确的字段进行
- 优化按维修对象分摊的计算逻辑，使用成本金额作为分摊基准

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->