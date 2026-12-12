---
decision_id: -G/zhi2-web-admin-80f21a51-config
source_repo: 苏住房G/zhi2-web-admin
commit_sha: 80f21a51e85b3d7cb8e243c04eb3c173e1155d42
created: 2026-09-10
dedup_key: config:8699565618d3475a
memory_type: config
---

# feat(request): add error handling utilities for network issues



- Exported `showErrorDialog` for broader usage in the application.
- Introduced `showTransportError` to handle network errors and display user-friendly messages.
- Updated `accountInfo` component to utilize the new error handling functions, improving user feedback during registration processes.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->