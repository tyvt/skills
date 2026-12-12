---
decision_id: -/zhi2-maintenance-c4015e7e-config
source_repo: 苏住房后端/zhi2-maintenance
commit_sha: c4015e7ee1b22525556eac0bf83c69e45a613db1
created: 2026-03-31
dedup_key: config:d50710efe8b07bd1
memory_type: config
---

# feat(fundWithdraw): 优化支取金额的批量更新逻辑



- 在 BookkeepingBankServiceImpl 中新增参数传递，实现累计支取金额的计算
- 调整账户金额计算方法，累加已支取金额到对应对象的 drawAmount 字段
- 新增 FundWithdrawScopeMapper 的批量更新接口 updateDrawAmountBatchById
- 通过 MyBatis XML 配置实现批量按 ID 更新 drawAmount 字段
- 交易明细中按批次更新 drawAmount，实现数据同步更新
- 批量更新支取金额后实时更新账户余额，保证数据一致性

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->