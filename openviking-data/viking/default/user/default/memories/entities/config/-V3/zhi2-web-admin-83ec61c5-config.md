---
decision_id: -V3/zhi2-web-admin-83ec61c5-config
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: 83ec61c583af145b9a2571b4bd4daefec137932b
created: 2026-10-12
dedup_key: config:7ad1cf02a14df43f
memory_type: config
---

# Enhance AnnexUpload and AppendixPackageSection components for lease personnel management



- Added new props and computed properties to the AnnexUpload component to support additional configurations for handling uploads in a "config only" mode.
- Implemented logic to manage uploads and emit relevant appendix IDs based on the new configurations.
- Introduced a new LeasePersonnelAppendixBlock component to encapsulate the AppendixPackageSection for lease personnel, improving modularity and reusability.
- Updated various contract chapter components to utilize new SzSelect component for better user interaction and selection handling.
- Refactored styles and layout in contract components to enhance readability and maintainability.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->