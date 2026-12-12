---
decision_id: estate-manage/zhi2-maintenance-80c633ee-bug_fix
source_repo: estate-manage/zhi2-maintenance
commit_sha: 80c633ee2b783efd97f3091daccd0159a06aa765
created: 2026-07-22
dedup_key: bug_fix:e43d565cd75399a8
memory_type: bug_fix
---

# fix(mapper): 修正退款查询中的参数名称错误



- 将 keyword 参数名更正为 keyWord 以匹配实际传入参数
- 确保查询条件能够正确接收关键字搜索参数
- 保持原有的模糊查询逻辑不变

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->