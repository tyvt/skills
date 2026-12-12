---
decision_id: -C/zhi2-mobile-shimin-85cb8acc-config
source_repo: 苏住房C/zhi2-mobile-shimin
commit_sha: 85cb8acc001f7d4f483fd62124d0a8802f4df03f
created: 2026-08-24
dedup_key: config:2cabe060ead02826
memory_type: config
---

# feat: enhance component functionality and improve UI consistency



- Added polyfill for Weixin system info in main.ts.
- Updated ZsButton component to support disabled state based on loading status.
- Modified ZsEmpty component to include a description prop for better user feedback.
- Refactored ZsImage component to streamline subpackage handling.
- Improved ZsPicker component by adding a key attribute to v-for loop for better performance.
- Adjusted various pages to utilize the new ZsEmpty description prop for empty states.
- Introduced a new utility function to retrieve current page query parameters for better URL handling.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->