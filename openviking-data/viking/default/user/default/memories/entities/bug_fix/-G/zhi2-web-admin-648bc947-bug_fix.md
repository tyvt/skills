---
decision_id: -G/zhi2-web-admin-648bc947-bug_fix
source_repo: 榆林G/zhi2-web-admin
commit_sha: 648bc94750844f8c339c93ebb4b33d8fef8dc84d
created: 2026-08-07
dedup_key: bug_fix:4e94fa6fec2b7a22
memory_type: bug_fix
---

# fix(Navbar): ensure sidebar opens when navigating to home



- Added logic to open the sidebar if it is closed when the user navigates to the home page.
- Removed unnecessary sidebar toggle dispatch from the home view's created lifecycle hook for cleaner code.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->