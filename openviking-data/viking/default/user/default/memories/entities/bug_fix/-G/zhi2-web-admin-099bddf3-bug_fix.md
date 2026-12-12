---
decision_id: -G/zhi2-web-admin-099bddf3-bug_fix
source_repo: 苏住房G/zhi2-web-admin
commit_sha: 099bddf3493dd998c3625a9c6d812cb5d6e6aa70
created: 2026-09-17
dedup_key: bug_fix:4f927c60850798f7
memory_type: bug_fix
---

# fix(propertyDetail): improve community display formatting in detail view



- Added a new method `formatCommunityDisplay` to standardize the display of community names, ensuring consistency with the area mixin and data source.
- Updated the community label value assignment to utilize the new formatting method, enhancing clarity and preventing potential mismatches due to trimming or type issues.
- Included a void operation for `communityOptions` to ensure it is initialized properly.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->