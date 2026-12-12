---
decision_id: -V3/zhi2-web-admin-45bb47a5-config
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: 45bb47a5bb4e10ef7a80d84f7bfc1ce2c535d899
created: 2026-10-10
dedup_key: config:b503257f6ec7e4b5
memory_type: config
---

# Add project certificate dialog tests and enhance certificate management components



- Introduced a new test suite for the project certificate add dialog, validating the functionality of adding construction permits within project details.
- Updated the `AppendixRequirementCard` and `AppendixRequirementGrid` components to improve layout and margin handling for better UI consistency.
- Enhanced the `index.vue` file in the company admin section to support dynamic organ type handling, improving data context management.
- Refactored various components related to project management certificates, including the addition of new panels for state land and planning licenses, ensuring a cohesive user experience across the application.
- Improved the handling of project context in the certificate detail dialog, streamlining the process of saving and managing certificate data.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->