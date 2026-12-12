---
decision_id: estate-manage/zhi2-maintenance-22ca7a30-bug_fix
source_repo: estate-manage/zhi2-maintenance
commit_sha: 22ca7a30da057a2fe4fa7b3a24076236d12fedfc
created: 2026-01-31
dedup_key: bug_fix:84a8dcd84541c2ce
memory_type: bug_fix
---

# fix(feeCustomType): 修复预算决算业务类型处理逻辑



- 添加业务类型判断条件，仅在预算或决算类型时执行持久化操作
- 防止其他业务类型下错误调用费用明细对象列表处理方法
- 确保项目更新操作在所有业务类型下都能正确执行

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->