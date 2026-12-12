---
decision_id: -H5/zhi2-mobile-admin-h5-c-unlimited-63475ccf-bug_fix
source_repo: 无锡市区小程序嵌入H5/zhi2-mobile-admin-h5-c-unlimited
commit_sha: 63475ccfc4a3e002d23343b699564cb275b65f81
created: 2026-09-29
dedup_key: bug_fix:5ebee5cb135c438c
memory_type: bug_fix
---

# feat(eruda): implement modular initialization for eruda debugging console



- Replaced direct eruda initialization with a utility function to ensure safe and modular setup.
- Updated the main application and service page to utilize the new initEruda function for opening the console.
- Improved code organization by encapsulating eruda initialization logic in a dedicated utility file.

This change enhances maintainability and ensures that the eruda console can be initialized safely across different components.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->