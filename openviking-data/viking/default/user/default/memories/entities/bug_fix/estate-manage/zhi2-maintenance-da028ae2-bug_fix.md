---
decision_id: estate-manage/zhi2-maintenance-da028ae2-bug_fix
source_repo: estate-manage/zhi2-maintenance
commit_sha: da028ae2ad04a3dcea133374a635d4715d780f97
created: 2026-03-02
dedup_key: bug_fix:89ba3ce0304e2a55
memory_type: bug_fix
---

# fix(workflow): 修复审批流程中的撤回和驳回处理逻辑



- 在维护申请服务中添加对 REJECT_TO_INITIATOR 审批结果的处理
- 在维护项目服务中统一撤回和驳回给发起人的业务逻辑处理
- 确保共享金额在撤回或驳回时都能正确解冻
- 优化条件判断结构以支持多种审批结果类型的处理

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->