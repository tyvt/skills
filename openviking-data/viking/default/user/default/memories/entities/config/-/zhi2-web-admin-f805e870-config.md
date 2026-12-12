---
decision_id: -/zhi2-web-admin-f805e870-config
source_repo: 门户/zhi2-web-admin
commit_sha: f805e8701d8e2c876d24763cc3cc2123ff87210a
created: 2026-07-28
dedup_key: config:8bee6bbf8e791cad
memory_type: config
---

# Refactor API endpoints and update README for new base API path



- Updated the base API path from '/api/v2.0' to '//v2.0' across multiple files including README.md, vite.config.js, and various API calls.
- Introduced new API functions for application management, data import, and user context handling.
- Enhanced the login view and home page to utilize the new API structure.
- Added new components for application detail and listing, improving the portal's application management features.
- Implemented a unified portal API rewrite utility to streamline endpoint management.

This change aligns the frontend with the updated backend API structure, ensuring consistent communication with the server.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->