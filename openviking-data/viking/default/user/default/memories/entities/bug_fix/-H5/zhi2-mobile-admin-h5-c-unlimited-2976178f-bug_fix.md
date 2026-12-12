---
decision_id: -H5/zhi2-mobile-admin-h5-c-unlimited-2976178f-bug_fix
source_repo: 无锡市区小程序嵌入H5/zhi2-mobile-admin-h5-c-unlimited
commit_sha: 2976178f5399c183f623e7659886b39b3c1a908e
created: 2026-09-10
dedup_key: bug_fix:c5e0de75864312a5
memory_type: bug_fix
---

# fix(contracts): temporarily hide attachments section in contracts page



- Updated the contracts page to conditionally display the attachments section based on the new showAttachments variable.
- Set showAttachments to false to hide the file list for now, with a comment indicating the intention to restore it later.

This change improves the clarity of the contracts page by removing unnecessary elements until they are needed.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->