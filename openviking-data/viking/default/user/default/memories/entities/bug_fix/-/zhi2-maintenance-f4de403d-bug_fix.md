---
decision_id: -/zhi2-maintenance-f4de403d-bug_fix
source_repo: 苏住房后端/zhi2-maintenance
commit_sha: f4de403d7b8a640d8680f61efca9182b0fd49fea
created: 2026-02-10
dedup_key: bug_fix:e21334f93e474d54
memory_type: bug_fix
---

# fix(fundWithdraw): 修复资金提取申请中的支付类型验证和查询逻辑



- 移除 FundWithdrawApplyPreviewDto 中 payType 字段的非空验证注解
- 删除未使用的 MaintenanceProjectDto 导入
- 优化 contractPayDetail 查询逻辑，添加支付类型的条件判断
- 修复获取首个 contractPayDetail 的重复调用问题
- 添加维修费类型的特殊处理逻辑，确保支付类型验证只在特定情况下执行
- 优化资金提取申请流程中的支付明细查询条件
- 修复打印配置中维护项目的查询方式，直接使用实体类而非 DTO

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->