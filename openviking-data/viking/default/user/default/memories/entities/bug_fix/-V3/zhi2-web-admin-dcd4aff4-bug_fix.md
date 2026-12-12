---
decision_id: -V3/zhi2-web-admin-dcd4aff4-bug_fix
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: dcd4aff4bddff4f3b3c690877d496a5ebd8b9179
created: 2026-09-03
dedup_key: bug_fix:f997dcac1b427751
memory_type: bug_fix
---

# fix: update ConfigDialog.vue for form handling and API requests



- Changed dialogMode to dialogFormMode for better clarity in the view condition.
- Updated API request methods from PUT to POST for updating flow configurations, ensuring correct endpoint usage.
- Adjusted the add flow configuration API call to use the appropriate endpoint.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->