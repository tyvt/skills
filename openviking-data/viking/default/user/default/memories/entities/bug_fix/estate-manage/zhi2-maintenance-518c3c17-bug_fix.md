---
decision_id: estate-manage/zhi2-maintenance-518c3c17-bug_fix
source_repo: estate-manage/zhi2-maintenance
commit_sha: 518c3c1761d0b3f1708634609f45a9274707f622
created: 2026-02-27
dedup_key: bug_fix:e349c9e986d9b9c5
memory_type: bug_fix
---

# fix(allocation): 解决费用构成子项数据清理问题



- 在分配服务中添加费用构成子项数据清理逻辑
- 移除费用自定义类型组查询中的多余条件
- 修复项目分享标志更新时缺少数据库操作的问题

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->