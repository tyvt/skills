---
decision_id: -G/zhi2-web-admin-361c7a5b-config
source_repo: 惠山二期G/zhi2-web-admin
commit_sha: 361c7a5bf5390e7c666c9ffbc645bd63273f3ee7
created: 2026-10-15
dedup_key: config:51a34f213cadd296
memory_type: config
---

# Add home page API and mock data implementation



- Introduced a new home.js file containing API functions for fetching key data, check data, benefit data, task counts, repair data, and study lists.
- Implemented mock data for the home page to facilitate development and testing without relying on backend services.
- Enhanced the Sidebar component to utilize new home route utilities for improved path matching and menu activation.
- Updated router and permission modules to support new home route handling and prevent duplicate home routes.
- Added utility functions for canonicalizing home paths and managing home menu routes.
- Refactored various components to integrate new data structures and improve user experience on the home page.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->