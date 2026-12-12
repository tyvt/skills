---
decision_id: estate-manage/data-property-44e36eb7-bug_fix
source_repo: estate-manage/data-property
commit_sha: 44e36eb7afaa58888c40410fd281d3cca0c00302
created: 2026-02-04
dedup_key: bug_fix:068ab05595856b52
memory_type: bug_fix
---

# refactor(fundWithdraw): 优化资金支用分摊计算逻辑



- 修复合同支付明细重复申请支用的验证问题
- 添加预览模式支持，区分正式保存和预览操作
- 重构分摊清册计算方法，返回计算结果用于数据回写
- 实现精确的金额分配算法，支持专项、自筹、本金、利息金额的准确分摊
- 优化数据库操作顺序，先删除后插入避免数据冲突
- 添加金额验证和边界检查，确保分摊计算的准确性
- 简化代码结构，移除不必要的变量声明和循环计算

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->