---
decision_id: -G/zhi2-web-admin-c7e1ad21-config
source_repo: 无锡市区G/zhi2-web-admin
commit_sha: c7e1ad21cdfaf58767efdfa52984f025e2bd4f9e
created: 2026-07-01
dedup_key: config:c18edf4fa2830387
memory_type: config
---

# Refactor flow API handling in OperationBtnGroup and ZsSubmit components



- Updated the components to utilize a new method for resolving business APIs, improving error handling for unconfigured flows.
- Added busCode and form props to ZsSubmit for enhanced functionality.
- Simplified the cancellation logic in OperationBtnGroup to check for approval API availability before proceeding.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->