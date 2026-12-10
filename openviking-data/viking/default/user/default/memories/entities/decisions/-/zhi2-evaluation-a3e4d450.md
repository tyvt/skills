---
decision_id: -/zhi2-evaluation-a3e4d450
source_repo: 苏住房后端/zhi2-evaluation
commit_sha: a3e4d4502ec9ea53e6c416a1421f6a403ce281b2
created: 2026-10-31
dedup_key: 75bf0bb3b91eba33
---

# fix(evaluation): 督办提醒接口权限点由 :reply 修正为 :supervise



/manual 触发督办提醒接口原先复用整改回复的权限点 evaluation:rectification:reply，
与前端「督办提醒」按钮要求的 evaluation:rectification:supervise 不一致，
导致非超管角色下按钮不渲染、或授予 :reply 后语义混淆。改为独立权限点。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->