---
decision_id: -H5/zhi2-mobile-admin-h5-c-unlimited-43cac42c-bug_root_cause
source_repo: 无锡市区小程序嵌入H5/zhi2-mobile-admin-h5-c-unlimited
commit_sha: 43cac42c1461971be019d7d97b76cab808722f18
created: 2026-08-03
dedup_key: bug_root_cause:b3c74d023aa19434
memory_type: bug_root_cause
changed_files: src/pages_owner/project/info/index.vue,src/utils/index.js
---

# 功能：增强 物业详情获取 and logging in project info page



- Added detailed logging for property detail fetching and surrounding area search.
- Improved handling of cases where property coordinates are not configured, ensuring markers are reset appropriately.
- Updated search functionality to handle errors gracefully and log relevant information for debugging.
- Refactored the initialization of map keys with additional logging for better traceability.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->