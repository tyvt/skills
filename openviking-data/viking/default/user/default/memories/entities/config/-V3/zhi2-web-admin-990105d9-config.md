---
decision_id: -V3/zhi2-web-admin-990105d9-config
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: 990105d9c9936da3bf6781d72a9850b29671da92
created: 2026-10-21
dedup_key: config:9c9b57e16d6a20af
memory_type: config
---

# feat(institutionRegister): enhance appendix display logic and navigation handling



- Updated the institution registration test to reflect changes in the visibility of authorization documents based on the admin type.
- Refactored the appendix handling logic to ensure that the authorization letter is always displayed, while the trustee ID card is only shown in the trustee scenario.
- Introduced a new utility for handling back navigation from detail pages, allowing for silent returns when no valid menu route is found.
- Enhanced various components to utilize the new back navigation logic, improving user experience during navigation.
- Updated JSON configuration files to reflect changes in routing and menu visibility for company admin management.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->