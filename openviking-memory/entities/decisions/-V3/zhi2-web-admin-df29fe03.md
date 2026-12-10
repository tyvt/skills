# refactor: replace Message component with msgError method for error handling in placeApproval view（记录）

---
decision_id: -V3/zhi2-web-admin-df29fe03
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: df29fe03dba1e5277208f11936d430d6e7dfdbd7
created: 2026-10-20
dedup_key: 3203c846fac0a48c
---

# refactor: replace Message component with msgError method for error handling in placeApproval view



- Updated error handling in the placeApproval view to use a custom msgError method instead of the Message component from element-ui.
- This change improves consistency in error messaging throughout the component.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->