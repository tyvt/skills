---
decision_id: -/zhi2-maintenance-a13e74ed-bug_fix
source_repo: 苏住房后端/zhi2-maintenance
commit_sha: a13e74ed26d05e813e87f64ad15688e8dae6a554
created: 2026-03-12
dedup_key: bug_fix:af3960839c835236
memory_type: bug_fix
---

# fix(fundWithdraw): 修复进度款申请阶段限制问题



- 在资金提取申请服务中添加项目状态9的检查条件
- 确保进度款只能在项目状态7、8、9阶段进行申请
- 防止在不合规的项目阶段提交进度款申请

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->