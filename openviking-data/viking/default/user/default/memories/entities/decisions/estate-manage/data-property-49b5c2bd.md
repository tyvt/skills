---
decision_id: estate-manage/data-property-49b5c2bd
source_repo: estate-manage/data-property
commit_sha: 49b5c2bd810123bbb1354a487b63fd92317702c5
created: 2026-01-29
dedup_key: 13fea9090c4ef8da
---

# fix(fee): 修复费用自定义类型更新逻辑



- 将 feeCustomTypeService.update 调用改为 getBaseMapper().updateById
- 添加预算和决算业务类型的条件判断
- 仅在预算或决算类型时设置 persist 标志并处理费用详情对象列表
- 修复项目更新时的业务逻辑流程


<!-- MEMORY_FIELDS
{
  "version": 1
}
-->