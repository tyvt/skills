---
decision_id: -C/zhi2-mobile-shimin-a7e1583f-config
source_repo: 苏住房C/zhi2-mobile-shimin
commit_sha: a7e1583fd70db99305129a50f21fa0bd0f3ca23e
created: 2026-08-26
dedup_key: config:e3d31bb0fb17e3fd
memory_type: config
---

# feat: implement Weixin subpackage patching and enhance image handling



- Added a new plugin to the Vite configuration for patching vendor paths in Weixin subpackages.
- Introduced scripts for relocating datetime-picker and uni-icons, ensuring vendor paths point to the main package.
- Updated ZsImage component to support subpackage attributes and improved image handling across various pages.
- Enhanced form validation by marking required fields in the registration process for better user experience.
- Refactored image loading logic in multiple components to ensure consistent display and handling of assets.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->