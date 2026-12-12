---
decision_id: -V3/zhi2-web-admin-d0840a3c-config
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: d0840a3c58d372ff7ca0db7fd57aaf8e30683a03
created: 2026-09-18
dedup_key: config:1578f334f888a8d6
memory_type: config
---

# refactor: update imports and enhance VendeeTab functionality



- Changed the import path for getConfigKey to use the new API structure.
- Replaced veDomicileLocationOptions with areas from Vuex in VendeeTab for better state management.
- Removed unused getArea function from contractRequest.js to clean up the codebase.
- Improved the PermitHistoryPanel component by normalizing history rows and enhancing the view handling logic.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->