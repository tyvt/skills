# fix(regionBankAuth): correct delete version API endpoint（记录）

---
decision_id: -G/zhi2-web-admin-bfd805ea
source_repo: 苏住房G/zhi2-web-admin
commit_sha: bfd805eaae21b68d1bed70ffcc06aeabd9936736
created: 2026-08-21
dedup_key: 8ceea1ca645305ba
---

# fix(regionBankAuth): correct delete version API endpoint



- Updated the delete version API call in handleDeleteVersion method to use authId instead of pendingVersionId for accurate deletion of the specified version.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->