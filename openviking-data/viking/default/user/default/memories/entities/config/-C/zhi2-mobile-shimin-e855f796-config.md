---
decision_id: -C/zhi2-mobile-shimin-e855f796-config
source_repo: 苏住房C/zhi2-mobile-shimin
commit_sha: e855f796033b784687edaef5ece6487b110418c0
created: 2026-07-14
dedup_key: config:69a3e641fe8bb736
memory_type: config
---

# feat: Integrate token retrieval in user initialization process



- Added getTokenV1 API call to fetch and store the V1 token during user initialization.
- Updated userStore to handle the new token, improving user session management and authentication flow.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->