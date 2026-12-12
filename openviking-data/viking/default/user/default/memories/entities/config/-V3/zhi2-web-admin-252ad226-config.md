---
decision_id: -V3/zhi2-web-admin-252ad226-config
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: 252ad22610d2d9161a1e7f475f7eeb030d1b64ab
created: 2026-09-20
dedup_key: config:bdc59478ba2ec8c9
memory_type: config
---

# feat: enhance appendix package handling and UI components



- Added a new utility function `sortAppendixPackages` to sort appendix packages based on their configuration sort order, ensuring stable sorting.
- Introduced tests for `mapAppendixPackageToFileList` to validate sorting and menu display logic.
- Updated `AppendixRequirementCard.vue` to conditionally render required markers based on the new computed property.
- Refactored `AppendixPackageSection` to utilize the new sorting function for improved package display.
- Enhanced the `Navbar` and `variables` styles to adjust sidebar widths for better layout consistency.
- Added a new `agencyApplyOverview.js` utility for managing agency application statuses and conditions.
- Implemented a new `AppendixPictureUpload` component for handling file uploads in agency branch dialogs, improving user experience.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->