---
decision_id: -/data-property-93e0bbbe-config
source_repo: 苏住房后端/data-property
commit_sha: 93e0bbbe884feb5a4b38b59c2d8d19595b85b6ce
created: 2026-02-10
dedup_key: config:ff559fbc96817cf6
memory_type: config
---

# feat(fundWithdraw): 添加预算和决算动用金额字段



- 在 FundWithdrawApply 实体中新增 COST_AMOUNT_BUDGET 和 COST_AMOUNT_FINAL 字段
- 添加预算动用金额和决算动用金额的数据映射配置
- 在服务实现中补充预算动用维修费和决算动用维修费的赋值逻辑
- 完善资金提取申请中的专户、自筹等相关金额计算和设置

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->