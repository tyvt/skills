---
decision_id: -C/zhi2-mobile-shimin-99f286d7-config
source_repo: 苏住房C/zhi2-mobile-shimin
commit_sha: 99f286d7a9400dfba44dba09e5dda178430b4621
created: 2026-07-03
dedup_key: config:92bc2847b41bfc07
memory_type: config
---

# feat: Enhance query string handling in gateway API



- Introduced parseQueryString and splitBackendUrl functions to improve query parameter parsing and URL handling.
- Updated request interceptor to utilize the new functions, allowing for better integration of query parameters with the bizContent object.
- Refactored serializeQueryParams to maintain compatibility with the new query handling logic.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->