# 摘要
The 2026-12-10 handoff recorded that APPLICANT_USER_ID was the only allowed isolation key, CREATE_USER was prohibited, currentUserId() returns Long, and DTO/comparison values must use String.valueOf with null preserved as null.
# 2026-12-10 (Thursday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-v3-szfc-mgmt-be]**: ...null 不过滤返回全量，SSO 补真后自动隔离。`currentUserId()` 返回 Long，注入 DTO/比对时必须 `String.valueOf`（null→null）。
37 | - 用户四项确认：scope=前后端同步；...


<!-- MEMORY_FIELDS
{
  "event_name": "isolation_key_confirmed",
  "goal": "Confirm isolation key",
  "summary": "The 2026-12-10 handoff recorded that APPLICANT_USER_ID was the only allowed isolation key, CREATE_USER was prohibited, currentUserId() returns Long, and DTO/comparison values must use String.valueOf with null preserved as null.",
  "ranges": "56",
  "source_extraction_id": "588c09c918ac4b39b242992efde2dded",
  "version": 1,
  "memory_type": "events"
}
-->