---
decision_id: estate-manage/data-property-6188a8a0
source_repo: estate-manage/data-property
commit_sha: 6188a8a021c02c266112fd115810aeb65b3b07cd
created: 2026-01-28
dedup_key: b09962b9f172b2b4
---

# feat(allocation): 添加分摊撤销功能并优化支用申请流程



- 在AllocationService中添加撤销分摊相关方法定义
- 实现revokeShareAmount、revokeMaintenanceApply、revokeProjectBudget、revokeProjectFinal方法
- 添加支用申请删除时同时删除关联分摊记录的功能
- 优化支用申请预览和按类型创建功能
- 修复合同支付明细金额类型从Long改为BigDecimal
- 添加支用申请中支取专户金额和自筹金额字段映射
- 实现从项目生成支用申请时的质保金申请时间校验
- 完善支用申请金额计算逻辑和分摊清册生成
- 添加更新支用申请付款账户信息功能


<!-- MEMORY_FIELDS
{
  "version": 1
}
-->