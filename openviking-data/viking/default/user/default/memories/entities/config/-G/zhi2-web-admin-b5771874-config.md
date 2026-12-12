---
decision_id: -G/zhi2-web-admin-b5771874-config
source_repo: 苏住房G/zhi2-web-admin
commit_sha: b57718747d2b2a0c5f78de3aa586fe8ba90f23a2
created: 2026-07-31
dedup_key: config:11705953cda0b4dc
memory_type: config
---

# refactor(publicQuery): update routing and query parameters for asset filing



- Adjusted the asset filing configuration to correct the detail paths for '停车位备案' and '公共场地备案', ensuring they point to the appropriate components.
- Enhanced the `goEmptyFiling` methods in both `parkingTable` and `venueTable` components to include necessary query parameters for better navigation and data handling.
- Added logic in the `detail.vue` file to set the `contractType` based on the route query, improving the component's responsiveness to user input.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->