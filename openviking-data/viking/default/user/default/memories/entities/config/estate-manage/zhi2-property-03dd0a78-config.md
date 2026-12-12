---
decision_id: estate-manage/zhi2-property-03dd0a78-config
source_repo: estate-manage/zhi2-property
commit_sha: 03dd0a78b3d52176c1364d396fa8382a2cc4019d
created: 2026-06-08
dedup_key: config:72b60b26f694d493
memory_type: config
---

# feat(workOrder): 更新工单系统数据结构以支持对象字段



- 将当前受理人角色字段重命名为当前受理人对象字段
- 将操作人角色字段重命名为操作人对象字段
- 在满意度记录中添加评价内容字段
- 将转办对象字段重命名为被转办对象字段并添加新的转办人对象字段
- 将催办对象字段重命名为被催办对象字段并添加新的催办人对象字段
- 在转办记录中添加受理人、受理人对象和受理时间字段
- 更新数据库表结构以匹配新的字段命名规范
- 修改相应的数据访问层映射配置以支持新字段

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->