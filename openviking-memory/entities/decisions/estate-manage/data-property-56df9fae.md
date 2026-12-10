---
decision_id: estate-manage/data-property-56df9fae
source_repo: estate-manage/data-property
commit_sha: 56df9fae06f534ea9dc47c3ed4cd400e0a8573f6
created: 2026-01-31
dedup_key: 1eaa741235288be0
---

# refactor(transaction): 使用TransactionTemplate替代@Transactional注解实现事务管理



- 在AccountFrozenServiceImpl中引入TransactionTemplate并替换原有的@Transactional注解
- 在AllocationServiceImpl中引入TransactionTemplate并移除所有方法上的@Transactional注解
- 将原有的声明式事务改为编程式事务，通过transactionTemplate.execute包装业务逻辑
- 为可用余额计算添加日志输出以便调试跟踪
- 统一事务边界控制，确保业务操作的一致性


<!-- MEMORY_FIELDS
{
  "version": 1
}
-->