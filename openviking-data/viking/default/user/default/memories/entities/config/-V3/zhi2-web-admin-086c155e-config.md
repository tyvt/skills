---
decision_id: -V3/zhi2-web-admin-086c155e-config
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: 086c155e69f657890deb62c6ad0111946b156ca1
created: 2026-09-22
dedup_key: config:57747e06e29e702d
memory_type: config
---

# feat: add new E2E tests for company registration and basic information consistency



- Introduced new test cases for verifying the consistency of basic information and appendix packages during company registration for both developer and agency entities.
- Added helper functions to streamline the registration process and ensure proper validation of uploaded documents.
- Updated environment configurations to support new test scenarios, including default passwords for different company types.
- Enhanced existing test utilities to improve the robustness of E2E testing for company registration workflows.
- Refactored related components and helpers to align with the new testing requirements, ensuring better maintainability and clarity.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->