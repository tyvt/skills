---
decision_id: -/zhi2-web-admin-289703cb-bug_fix
source_repo: 门户/zhi2-web-admin
commit_sha: 289703cbc03c7651738bb5bf5b73065270417d25
created: 2026-10-20
dedup_key: bug_fix:0c63a4a90005e8dc
memory_type: bug_fix
---

# feat(portal): add portal theme constants and accent resolution logic



- Introduced a new file `portalTheme.js` containing color constants and portal segment definitions for better theme management.
- Implemented functions `normalizePortalSegment` and `resolvePortalAccent` to handle portal segment normalization and accent color resolution based on segment and kind.
- Updated E2E tests to validate portal header colors based on segment and added tests for rental portals and their interactions.
- Corrected the title in the fixture for contract queries to maintain consistency.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->