---
decision_id: -V3/zhi2-web-admin-f18af1d5-config
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: f18af1d50b2d5af6c905723a01d3bc6cb2534887
created: 2026-09-21
dedup_key: config:c892646130328ccf
memory_type: config
---

# feat: refactor building selection dialog and enhance entrust sale functionality



- Replaced the existing SelectBuildingDialog component with a new implementation using SelectDialog for improved flexibility.
- Introduced constants for building selection dialog options in entrustSaleConstants.js to streamline configuration.
- Updated the EntrustBuildingTable component to utilize the new dialog structure and handle building selection more effectively.
- Modified the addBuildingFromDialog function to use a test ID for the confirmation button, enhancing testability.
- Updated version.json with the latest build time and git hash for tracking changes.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->