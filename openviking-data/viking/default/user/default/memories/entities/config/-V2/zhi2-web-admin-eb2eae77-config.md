---
decision_id: -V2/zhi2-web-admin-eb2eae77-config
source_repo: 无锡锡山V2/zhi2-web-admin
commit_sha: eb2eae77aeba7584cdafcd92f361a97d7b861c9d
created: 2026-07-29
dedup_key: config:d5bd2434284d9bd6
memory_type: config
---

# feat: add getDetailRequiredParams method to simplify API calls



- Introduced getDetailRequiredParams method in detail.vue files for both platformConfig and companyRecord components.
- This method eliminates the need for an id parameter in the getInfo and getOwnCompany API calls, streamlining data retrieval.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->