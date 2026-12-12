---
decision_id: -H5-aa801605-bug_fix
source_repo: 江阴H5
commit_sha: aa80160571d60c97138d16d54bcadf9f0ac3ac49
created: 2026-03-30
dedup_key: bug_fix:db1cabf3745d13b1
memory_type: bug_fix
---

# fix(zs-image): enhance image source resolution for static assets



- Implemented a static URL mapping for images in the zs-image component to ensure correct path resolution in H5 routing scenarios.
- Updated the computed property to prioritize static asset retrieval, improving reliability for image loading.
- Added comments for better understanding of the static image handling process.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->