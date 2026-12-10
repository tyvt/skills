---
decision_id: estate-manage/data-property-cbcd8b99
source_repo: estate-manage/data-property
commit_sha: cbcd8b990674dbef8564202eb51167a2890295d8
created: 2026-05-20
dedup_key: fab44d3f995cfd0d
---

# fix(building): 修正楼栋查询中的单元表关联条件



- 修改了单元表(t_unit)的关联条件，从building_id关联改为unit_id关联
- 添加了单元状态过滤条件tmu.the_state = '0'
- 移除了原有的状态判断条件(tmh.the_state = '0' or tmh.the_state is null)


<!-- MEMORY_FIELDS
{
  "version": 1
}
-->