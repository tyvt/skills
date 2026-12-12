---
decision_id: -V3/zhi2-web-admin-dc893538-config
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: dc893538a2e40b936705b93dfd77b9a13a8bcb16
created: 2026-10-21
dedup_key: config:2391dd4f34220f71
memory_type: config
---

# feat(companyRecord): enhance submission API handling and flow configuration



- Introduced default submission API paths for company record changes, allowing for customizable submission endpoints.
- Updated the submission functions to accept dynamic API paths, improving flexibility in handling different submission scenarios.
- Added a new utility function to resolve submission API paths based on flow configurations, enhancing integration with existing workflows.
- Improved error handling in the company admin detail view to manage routing and submission errors more effectively.
- Enhanced the personnel record detail view with a new button for initiating changes, streamlining user interactions.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->