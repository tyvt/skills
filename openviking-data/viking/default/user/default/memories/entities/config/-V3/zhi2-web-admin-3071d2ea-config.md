---
decision_id: -V3/zhi2-web-admin-3071d2ea-config
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: 3071d2eaae604154df80b6480c810744df37608e
created: 2026-09-02
dedup_key: config:7297972334e7c2c9
memory_type: config
---

# feat(e2e): improve company record change tests and API request handling



- Refactored E2E test scripts for company record change workflows, enhancing login and detail retrieval processes.
- Introduced new utility functions for managing API request headers, ensuring proper authentication with Bearer tokens.
- Updated test assertions to improve visibility checks for save and submit buttons in the change form.
- Enhanced route handling in authentication helpers to streamline navigation and improve test reliability.
- Added new query parameter handling in company registration views to support specific organizational types.
- Improved state management in company record detail views to control the visibility of submission buttons based on data persistence.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->