---
decision_id: -C/zhi2-mobile-shimin-28042050-config
source_repo: 苏住房C/zhi2-mobile-shimin
commit_sha: 2804205010b72914bd01a675fd2041752e618694
created: 2026-08-04
dedup_key: config:f63eacaf8158d2ea
memory_type: config
---

# feat: Enhance propose page to support complexId parameter



- Updated the propose page to retrieve complexId from route options on load, allowing for dynamic data fetching based on the selected complex.
- Modified menu route mappings to pass complexId as a query parameter, ensuring proper navigation to the propose page with context-specific data.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->