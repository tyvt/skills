---
decision_id: estate-manage/zhi2-property-cbb543af-bug_fix
source_repo: estate-manage/zhi2-property
commit_sha: cbb543af820ea083289e20fecc84238fef5dc3b3
created: 2026-07-06
dedup_key: bug_fix:e0fb1aef57fb7613
memory_type: bug_fix
---

# fix(workOrder): 添加工单评价状态描述



- 在工单应用服务中添加了评价状态的描述映射
- 在工单服务实现中添加了评价状态的描述映射
- 确保进度类型为EVALUATE时显示正确的中文描述"已评价"

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->