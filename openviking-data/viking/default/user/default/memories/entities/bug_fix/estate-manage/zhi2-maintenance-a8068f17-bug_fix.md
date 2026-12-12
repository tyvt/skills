---
decision_id: estate-manage/zhi2-maintenance-a8068f17-bug_fix
source_repo: estate-manage/zhi2-maintenance
commit_sha: a8068f177aed64497894e6e1ceb87fe29f68b70e
created: 2026-04-15
dedup_key: bug_fix:edabe794e17e9aff
memory_type: bug_fix
---

# refactor(fundWithdraw): 优化资金提取申请的支付明细查询逻辑



- 在 FundWithdrawApplyMapper 中新增 queryPendingPayDetailsByContractNos 方法
- 提取公共 SQL 片段 pendingPayDetailSharedRuleJoin 和 pendingPayDetailSharedRuleWhere
- 将原有的复杂查询条件重构为可复用的 SQL 片段
- 简化 FundWithdrawApplyServiceImpl 中的支付明细查询实现
- 移除冗余的 LambdaQueryWrapper 查询方式
- 添加完整的单元测试覆盖异常情况和边界场景
- 新增测试方法验证支付类型为空时的异常处理
- 添加对合同匹配和支付明细查询的测试用例

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->