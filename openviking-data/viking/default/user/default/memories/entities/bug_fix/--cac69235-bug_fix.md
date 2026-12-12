---
decision_id: --cac69235-bug_fix
source_repo: 苏住房后端
commit_sha: cac692350e0aef23ed9ccb77a9e9d14096cecadf
created: 2026-01-30
dedup_key: bug_fix:e2870f98c1342133
memory_type: bug_fix
---

# refactor(account): 优化账户冻结服务的并发控制和维修费用分摊逻辑



- 引入RLockUtil分布式锁机制，防止账户批量更新时的并发问题
- 重构账户冻结方法，通过账户列表生成唯一锁key进行锁定操作
- 为资金提取扣款方法添加事务注解确保数据一致性
- 修复维修费用按金额占比分摊的计算逻辑，使用维修项预算金额替代申请金额
- 优化资金提取扣款流程的锁定范围，将整个业务逻辑包装在分布式锁内执行
- 修正费用自定义类型DTO中公司记录字段的文档描述错误

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->