---
decision_id: -V3/zhi2-web-admin-5bbae8b8-config
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: 5bbae8b85260d07519621057372b663f05e3ce6e
created: 2026-10-12
dedup_key: config:56a167ac42b430db
memory_type: config
---

# Add E2E tests for lease institution registration and opening processes



- Introduced new end-to-end tests for the lease institution registration and opening workflows in `lease-institution-register-flow.spec.js` and `lease-opening-real-api-flow.spec.js`.
- Implemented mock responses for API calls to facilitate testing of the registration and opening pages.
- Enhanced the `lease-entry-network-helpers.js` with functions to streamline the lease opening process, including form filling and appendix uploads.
- Updated the `appendix-package-helpers.js` to include new bus codes for lease opening requirements.
- Improved UI components for better visibility and interaction during the registration and opening processes, ensuring a seamless user experience.
- Added a new route for the lease entry network detail page to support the testing and management of lease openings.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->