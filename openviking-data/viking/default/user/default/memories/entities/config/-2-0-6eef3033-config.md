---
decision_id: -2-0-6eef3033-config
source_repo: 园区物管2.0
commit_sha: 6eef3033dc25e1240aaf8405a96a0049739962a1
created: 2026-03-04
dedup_key: config:1ff9d4a2c8c1b1e9
memory_type: config
---

# feat(maintenance): 添加支取明细查看功能



- 在项目费用申请表格中添加支取明细按钮
- 扩展操作列宽度以适应新增按钮
- 集成FundWithdrawScopeDialog组件用于显示支取明细
- 添加handleViewFundWithdrawScope方法处理明细查看逻辑
- 新增相关组件导入和注册配置

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->