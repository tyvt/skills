---
decision_id: estate-manage/zhi2-property-875dce62-bug_fix
source_repo: estate-manage/zhi2-property
commit_sha: 875dce6259f06626adbf63b119e17ecff5042e0a
created: 2026-06-16
dedup_key: bug_fix:ee889d83492b082b
memory_type: bug_fix
---

# fix(workorder): 修复工单启禁用状态常量定义错误



- 修正SatisfactionMetric实体中状态字段注释说明
- 修正WorkOrderCategory实体中状态字段注释说明
- 在WorkOrderAppController中使用常量替代硬编码状态值
- 更新WorkOrderConstants中启用和禁用状态的常量值定义
- 统一状态值含义为1表示启用、0表示禁用

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->