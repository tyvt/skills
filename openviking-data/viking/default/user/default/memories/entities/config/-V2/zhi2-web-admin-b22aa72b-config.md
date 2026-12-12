---
decision_id: -V2/zhi2-web-admin-b22aa72b-config
source_repo: 无锡锡山V2/zhi2-web-admin
commit_sha: b22aa72b3ec7415a6b927a15045d83dcb3b0abd6
created: 2026-06-25
dedup_key: config:aa3683aee664b9ea
memory_type: config
---

# Refactor approval and submission components to utilize dynamic API paths



- Updated `OperationBtnGroup`, `ZsSubmit`, and `ApprovalProcessDialog` components to use `getSubmitApi` and `getApprovalApi` for dynamic API endpoint resolution based on module and business names.
- Introduced `ensureFlowConfigured` utility to validate the configuration of approval flows before submission or approval actions.
- Removed hardcoded API paths in favor of a more flexible approach, enhancing maintainability and adaptability of the components.
- Added new utility functions in `flowApi.js` to streamline API path construction and flow configuration checks.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->