---
decision_id: estate-manage/data-property-3325ff66
source_repo: estate-manage/data-property
commit_sha: 3325ff66f00f58f543557b529e38f28cc01ef02f
created: 2026-02-04
dedup_key: 144b2d608d7ae27d
---

# feat(maintenance): 更新维护费用计算逻辑



- 修改FeeCustomTypeGrpServiceImpl中的合同金额计算方式，
  改为从MaintenanceApply中获取amountJ累加值
- 在FeeCustomTypeService中新增updateAmountJ方法用于更新决算金额
- 在FeeCustomTypeServiceImpl中实现updateAmountJ方法，
  包含决算金额和成本金额的更新逻辑
- 在FeeCustomTypeServiceImpl的装配返回对象中增加businessType字段
- 重构MaintenanceFeeDtlServiceImpl中的维修费用更新逻辑，
  使用新的updateAmountJ方法替代原有直接赋值方式
- 统一费用明细服务中的枚举导入方式并优化代码结构


<!-- MEMORY_FIELDS
{
  "version": 1
}
-->