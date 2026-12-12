---
decision_id: estate-manage/zhi2-maintenance-2ff5c0d8-bug_fix
source_repo: estate-manage/zhi2-maintenance
commit_sha: 2ff5c0d8f19db9548280dbf07782fb3d2aa1c3cb
created: 2026-03-02
dedup_key: bug_fix:4388ff50253cb5a9
memory_type: bug_fix
---

# feat(feeCustomType): 添加费用类型编辑校验功能



- 引入FundWithdrawApply和FundWithdrawApplyMapper依赖
- 注入fundWithdrawApplyMapper用于查询支取申请数据
- 实现费用类型更新前的校验逻辑
- 检查是否存在有效的支取申请关联当前费用类型
- 阻止已关联支取申请的费用类型被编辑
- 抛出服务异常提示用户费用构成已存在支取申请

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->