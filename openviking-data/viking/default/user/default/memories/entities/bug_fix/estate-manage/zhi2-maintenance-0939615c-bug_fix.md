---
decision_id: estate-manage/zhi2-maintenance-0939615c-bug_fix
source_repo: estate-manage/zhi2-maintenance
commit_sha: 0939615c7a32625a7d42425ec7e34b04c41f801d
created: 2026-03-02
dedup_key: bug_fix:56835128dc28a034
memory_type: bug_fix
---

# fix(allocation): 修复分摊服务异常处理及金额解冻逻辑



- 修复分摊失败时异常处理，记录错误日志并抛出ServiceException
- 优化维修申请删除时的金额解冻逻辑，统一调用allocationService.revokeShareAmount方法
- 在撤销审批流程中添加shareFlag判断条件，避免不必要的金额解冻操作
- 完善维修项目删除时的金额解冻逻辑，根据项目状态动态确定业务类型
- 在预算和决算流程的撤销操作中添加shareFlag判断，确保仅对需要分摊的项目进行金额解冻

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->