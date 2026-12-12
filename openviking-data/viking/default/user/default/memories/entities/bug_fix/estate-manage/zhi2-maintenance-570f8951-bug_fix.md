---
decision_id: estate-manage/zhi2-maintenance-570f8951-bug_fix
source_repo: estate-manage/zhi2-maintenance
commit_sha: 570f89519a279a682bdbb5125b55c631347a0f46
created: 2026-02-27
dedup_key: bug_fix:d0fa464376df9e32
memory_type: bug_fix
---

# feat(feeCustomTypeGrp): 添加维修费预算初始化功能



- 在服务接口中添加事务注解支持
- 实现维修费预算初始化方法，支持按金额占比分摊
- 优化查询逻辑，添加空数据时自动初始化机制
- 修复流操作中的变量引用问题
- 添加维修对象金额分配计算功能
- 实现数据库清理与批量插入操作

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->