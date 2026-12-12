---
decision_id: -V3/zhi2-web-admin-ee80aa0b-config
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: ee80aa0badc07629da2fcbe45d2c86e08675501b
created: 2026-10-08
dedup_key: config:e187a022b8792f1c
memory_type: config
---

# feat(institutionRegister): enhance appendix handling and upload functionality



- Introduced new API methods to retrieve appendix packages for institution registration, including configurations and uploaded attachments.
- Updated the institution registration flow to support loading and enriching uploaded appendix lists.
- Added utility functions to flatten and enrich appendix data for better integration with the registration steps.
- Enhanced end-to-end tests to verify the display of multiple uploaded attachments and their configurations in the registration process.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->