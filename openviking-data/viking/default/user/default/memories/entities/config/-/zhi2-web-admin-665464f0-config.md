---
decision_id: -/zhi2-web-admin-665464f0-config
source_repo: 园区公共收益/zhi2-web-admin
commit_sha: 665464f011e235e38fe998509193bf2d5edf92e1
created: 2026-07-03
dedup_key: config:559cfaa272726364
memory_type: config
---

# Refactor page request context to simplify header management



- Removed deprecated functions related to operation headers and context management.
- Introduced `getPageRequestHeaders` to consolidate header retrieval logic.
- Updated imports in `request.js` to reflect changes in header functions.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->