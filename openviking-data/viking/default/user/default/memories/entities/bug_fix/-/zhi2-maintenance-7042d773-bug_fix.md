---
decision_id: -/zhi2-maintenance-7042d773-bug_fix
source_repo: 苏住房后端/zhi2-maintenance
commit_sha: 7042d773b55bffb34b0431f05eedbcf498530714
created: 2026-02-10
dedup_key: bug_fix:f9d39d96dfad16da
memory_type: bug_fix
---

# fix(fundWithdraw): 修复资金提取申请中的支付类型验证和查询逻辑



- 添加维修费类型的支付类型必填验证
- 修改合同支付明细查询逻辑，支持按支付类型条件查询
- 实现合同支付明细的排序和空值处理
- 优化支付类型为空时的默认值设置逻辑
- 移除实体类中重复的支付类型非空验证注解

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->