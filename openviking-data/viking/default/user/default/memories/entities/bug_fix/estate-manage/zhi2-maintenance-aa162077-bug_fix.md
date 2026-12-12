---
decision_id: estate-manage/zhi2-maintenance-aa162077-bug_fix
source_repo: estate-manage/zhi2-maintenance
commit_sha: aa16207797a22d1d2ab6ff568aec8a81ad51ddd0
created: 2026-06-17
dedup_key: bug_fix:4cb3db15b513752a
memory_type: bug_fix
---

# fix(payment): 修复在线支付定时任务被注释的问题



- 启用被注释的支付订单定时查询功能
- 恢复每分钟执行的支付任务调度
- 确保超时未处理订单能够被及时查询处理

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->