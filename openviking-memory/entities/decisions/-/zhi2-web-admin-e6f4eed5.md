# Refactor assetLeaseApply component to replace permissions with businessName for permission checks（记录）

---
decision_id: -/zhi2-web-admin-e6f4eed5
source_repo: 园区公共收益/zhi2-web-admin
commit_sha: e6f4eed598f9ae9dc94c0a320d680c6edb1a1439
created: 2026-06-30
dedup_key: d4f0ea0237addb81
---

# Refactor assetLeaseApply component to replace permissions with businessName for permission checks



- Removed the permissions property from the component's props.
- Updated permission checks in the add and remove button attributes to use businessName instead of permissions.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->