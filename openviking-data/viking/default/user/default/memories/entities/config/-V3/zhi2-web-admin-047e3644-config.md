---
decision_id: -V3/zhi2-web-admin-047e3644-config
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: 047e364489b6db2b45514f1f9376caf1b8ced022
created: 2026-10-12
dedup_key: config:6cf14d7b84df4d99
memory_type: config
---

# Add E2E test for company admin addition and update related configurations



- Introduced a new end-to-end test for the company admin addition process in `company-admin-add-navigation.spec.js`.
- Updated `package.json` to include the new test command for the company admin addition.
- Enhanced `company-admin-menu-config.js` to define the new company admin list menu and deprecated the old reference.
- Added a new JSON output file for collected company admin routes to support testing and management.
- Refactored route handling in `permission.js` and utility functions in `ruoyi.js` to normalize table ID segments for better routing consistency.
- Improved UI components for better visibility and interaction during the company admin addition process, ensuring a seamless user experience.
- Updated `detail.vue` to enhance the display of admin status and improved layout in related components for better user experience.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->