---
decision_id: -G/zhi2-web-admin-c63218ef-config
source_repo: 无锡市区G/zhi2-web-admin
commit_sha: c63218ef48c9c26993f1679bcddda7c0856077b6
created: 2026-07-01
dedup_key: config:c51d4dd56d49dd4e
memory_type: config
---

# Refactor ApprovalProcessDialog components to enhance flow API handling



- Introduced moduleName and businessName props for better context in approval processes.
- Added computed properties to resolve module and business names from props or parent context.
- Updated form submission logic to utilize a new method for retrieving the approval API, improving error handling for unconfigured flows.
- Enhanced error messaging to provide clearer feedback when the approval API is not configured.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->