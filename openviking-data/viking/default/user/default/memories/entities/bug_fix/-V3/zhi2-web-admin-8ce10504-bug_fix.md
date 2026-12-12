---
decision_id: -V3/zhi2-web-admin-8ce10504-bug_fix
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: 8ce10504f2995c829b944b1ee9874044589c431e
created: 2026-09-28
dedup_key: bug_fix:433b5be6a614c07b
memory_type: bug_fix
---

# fix(agencyRegistration): update busCode references for basic info appendix



- Replaced instances of AGENCY_REGISTER_APPENDIX_BUS_CODE with AGENCY_BASIC_INFO_APPENDIX_BUS_CODE in test specifications to ensure correct validation of agency basic information.
- Added new busCode constants for agency and lease basic info appendix in the helpers and company record files.
- Refactored related functions to utilize the new busCode for improved clarity and maintainability.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->