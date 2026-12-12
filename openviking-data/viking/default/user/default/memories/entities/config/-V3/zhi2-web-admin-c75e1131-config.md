---
decision_id: -V3/zhi2-web-admin-c75e1131-config
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: c75e1131e69434ba41bc33383db541812e5664e8
created: 2026-09-18
dedup_key: config:d1263ae00cf83141
memory_type: config
---

# feat: implement contract deletion functionality in commercial housing sales



- Added a new test case for deleting draft contracts in the contract signing flow.
- Introduced a helper function to delete the first deletable contract from the list.
- Updated the contract sign page response handling to include deletion requests.
- Refactored the contract deletion logic to support a bare ID array in the request body.
- Enhanced the UI components to display building numbers alongside building codes for better clarity.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->