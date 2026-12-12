---
decision_id: --1d8f1e0a-bug_fix
source_repo: 苏住房后端
commit_sha: 1d8f1e0ab506ad1b9be5c73a28efcef03a50be8a
created: 2026-02-24
dedup_key: bug_fix:25a2b69da8da4dd6
memory_type: bug_fix
---

# fix(flowable): 修复驳回任务时审批信息构建问题



- 根据提交信息的结束时间设置流程结束标志和结束时间
- 移除原有的流程终止逻辑，确保驳回操作只移动到目标节点
- 添加父用户任务列表处理逻辑，获取历史流程实例结束时间
- 重构审批信息VO构建过程以正确处理驳回场景

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->