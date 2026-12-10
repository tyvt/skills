---
decision_id: estate-manage/data-property-fe1bebc2
source_repo: estate-manage/data-property
commit_sha: fe1bebc27ecd7edd1ec3217a5c585e644acd1e84
created: 2026-01-30
dedup_key: b20bc87970beb184
---

# fix(feeCustomTypeGrp): 修复自定义费用类型分组查询和状态设置问题



- 修复查询条件从id改为feeCustomTypeId以正确匹配数据
- 添加分组数据保存前的状态设置确保数据有效性
- 添加对象数据保存前的状态设置确保数据完整性


<!-- MEMORY_FIELDS
{
  "version": 1
}
-->