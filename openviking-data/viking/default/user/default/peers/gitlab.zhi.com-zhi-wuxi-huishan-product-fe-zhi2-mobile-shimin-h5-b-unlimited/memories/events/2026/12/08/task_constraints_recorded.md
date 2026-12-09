# Summary
For bug 7120, the user set constraints that commit and Zentao writeback must wait until the verification gate passes, a Zentao task confirmation means commit/push and writeback without asking again, the approved plan must not be changed, the resident browser job must not be killed with job_kill, and the build must not be rerun.
# 2026-12-08 (Tuesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-wuxi-huishan-product-fe-zhi2-mobile-shimin-h5-b-unlimited]**: ...禅道任务确认即默认提交推送+回写、不二问；不改已批准方案；不 job_kill browser 常驻 job；不重跑 build
- 待办：验证③门户分支 → 前端验证门（截图自检+present+用户确认）→ 提交推送+禅道回写附图 → 清理产物与 job_list

<!-- MEMORY_FIELDS
{
  "event_name": "task_constraints_recorded",
  "goal": "Record task constraints",
  "summary": "For bug 7120, the user set constraints that commit and Zentao writeback must wait until the verification gate passes, a Zentao task confirmation means commit/push and writeback without asking again, the approved plan must not be changed, the resident browser job must not be killed with job_kill, and the build must not be rerun.",
  "ranges": "7",
  "source_extraction_id": "94f00ecd45e8403f833bb6681aa9a247",
  "version": 1,
  "memory_type": "events"
}
-->