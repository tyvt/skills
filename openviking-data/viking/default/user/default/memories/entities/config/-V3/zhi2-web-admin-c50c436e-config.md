---
decision_id: -V3/zhi2-web-admin-c50c436e-config
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: c50c436e8a78cb64b6a203374f5c291a46f07732
created: 2026-10-12
dedup_key: config:23fab0c40f7d366c
memory_type: config
---

# Enhance appendix configuration handling and streamline lease personnel components



- Updated `normalizeAppendixConfig` to include `configAppendixName`, ensuring consistent naming across configurations.
- Refactored `AnnexUpload` and `AppendixPackageSection` components to support new props for managing fetch behavior and reduce redundant calls.
- Simplified lease personnel appendix visibility logic by removing unnecessary secondary bus code references and enhancing the handling of attachment lists.
- Improved the `LeasePersonnelDetail` and `LeasePersonnelAppendixBlock` components for better integration and clarity in managing personnel data.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->