---
decision_id: -C/zhi2-mobile-shimin-fc63cc81-config
source_repo: 苏住房C/zhi2-mobile-shimin
commit_sha: fc63cc81a63040292e5b3b028e378857eb977c65
created: 2026-07-02
dedup_key: config:aaf300e00cf6a5c4
memory_type: config
---

# feat: Update gateway version and refine API endpoint



- Updated the version in gateway.js from '2.0' to '2.1' to reflect the latest API changes.
- Modified the loginByTicketSfb function in security.js to remove the versioning from the API endpoint, streamlining the request URL.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->