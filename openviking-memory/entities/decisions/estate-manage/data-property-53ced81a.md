---
decision_id: estate-manage/data-property-53ced81a
source_repo: estate-manage/data-property
commit_sha: 53ced81a34e4ce5914f584213ef0a2013efea121
created: 2026-02-02
dedup_key: d6e68e9961f5f5b4
---

# fix(fee): 修复维修费用金额验证和设施名称获取逻辑



- 添加维修费金额明细的空值和负数验证
- 验证动用与不动用金额之和等于合同金额
- 将设施名称获取从facilityService改为maintenanceApplyService
- 修复维修项目统计中的金额计算错误
- 添加费用明细完整性验证调用


<!-- MEMORY_FIELDS
{
  "version": 1
}
-->