---
decision_id: -G/zhi2-web-admin-1f793077-config
source_repo: 苏住房G/zhi2-web-admin
commit_sha: 1f793077a53d31bcbe1614b234abf174b7819091
created: 2026-08-05
dedup_key: config:06c4405492f53f82
memory_type: config
---

# feat(sidebar): implement sidebar active path logic and enhance menu activation



- Added a utility function `getSidebarActivePath` to determine the active path for sidebar menu highlighting, consolidating detail paths to their corresponding list menus.
- Updated `RecursiveMenu.vue` to utilize the new active path logic, improving the accuracy of menu item activation based on the current route.
- Introduced constants for detail paths and list paths to streamline sidebar navigation and enhance maintainability.
- Created new detail components for various source departments to support the updated routing structure.

This enhances the user experience by ensuring the sidebar reflects the correct active state based on the current route.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->