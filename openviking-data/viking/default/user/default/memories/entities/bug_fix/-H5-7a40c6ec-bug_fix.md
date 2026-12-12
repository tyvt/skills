---
decision_id: -H5-7a40c6ec-bug_fix
source_repo: 江阴H5
commit_sha: 7a40c6ecb891b9fe9e178b5e3103f709f183e69c
created: 2026-03-31
dedup_key: bug_fix:65c4df03df9c7775
memory_type: bug_fix
---

# fix(pages): update quarter value retrieval in balancePublicity and benefit pages



- Changed the property used to find the quarter label from `value` to `dictValue` for consistency in data retrieval.
- Updated the computed property in balancePublicity and the getQuarter function in benefit to reflect this change.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->