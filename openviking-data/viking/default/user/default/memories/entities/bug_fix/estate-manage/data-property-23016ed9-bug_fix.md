---
decision_id: estate-manage/data-property-23016ed9-bug_fix
source_repo: estate-manage/data-property
commit_sha: 23016ed99647bb2af549d61ec90cdeb271ee52de
created: 2026-03-06
dedup_key: bug_fix:e5eb550856cb067b
memory_type: bug_fix
---

# refactor(allocation): 优化分配服务中的锁机制实现



- 在revokeShareAmount方法中使用小区编码作为锁键值以提高并发性能
- 在terminateShareAmount方法中使用小区编码作为锁键值以提高并发性能
- 为维修申请服务中的批量删除操作添加分布式锁保护
- 为维修申请撤销提交操作添加分布式锁保护
- 为维修项目预算流程中的撤回操作添加分布式锁保护
- 为维修项目终审流程中的撤回操作添加分布式锁保护
- 为维修项目批量撤回操作添加分布式锁保护
- 添加业务类型验证并抛出异常处理不支持的业务类型
- 移除原有的基于业务编码的锁策略改用基于小区编码的锁策略

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->