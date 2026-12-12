---
decision_id: estate-manage/zhi2-maintenance-16911989-bug_fix
source_repo: estate-manage/zhi2-maintenance
commit_sha: 16911989352306b7fc119cc4e2205c196dbe2b8f
created: 2026-01-29
dedup_key: bug_fix:a47682ac7ad53e54
memory_type: bug_fix
---

# feat(account): 实现账户冻结金额批量支取功能



- 新增 AccountFrozenChange 和 AccountDrawChange 领域模型
- 添加 FundWithdrawScopeDrawDto 数据传输对象用于支取操作
- 在 AccountFrozenService 中新增 drawAmountByFundWithdrawScope 方法
- 实现批量支取账户金额的核心业务逻辑，包括余额校验和扣减
- 添加按账户查询账户信息的数据库映射方法
- 集成分摊模块中的资金支取解冻流程
- 移除原有的超额调整逻辑并优化额度不足异常处理

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->