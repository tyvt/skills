---
decision_id: estate-manage/zhi2-property-1217a5e8-bug_fix
source_repo: estate-manage/zhi2-property
commit_sha: 1217a5e822babdb53471c7737f24669f8771f152
created: 2026-06-25
dedup_key: bug_fix:341f12dd60b90bdf
memory_type: bug_fix
---

# fix(workOrder): 修复工单部门ID设置和查询逻辑



- 在工单创建时使用小区对应的部门ID，而非登录用户的部门ID
- 修改工单查询逻辑，支持按部门树结构进行递归查询
- 优化了部门层级关系的SQL查询实现
- 确保工单数据与正确的部门层级关联

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->