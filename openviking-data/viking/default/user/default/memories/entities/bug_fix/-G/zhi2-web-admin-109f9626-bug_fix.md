---
decision_id: -G/zhi2-web-admin-109f9626-bug_fix
source_repo: 苏住房G/zhi2-web-admin
commit_sha: 109f962667819d6b9927c695be0ef77e25dac5d7
created: 2026-10-08
dedup_key: bug_fix:07196a98f84eeb9c
memory_type: bug_fix
---

# fix(pubRegulatoryAccount): standardize bank selection parameters across components



- Updated bank selection dialogs and filter parameters to consistently use `isPubRegulatoryAccount: 1`.
- Refactored tree parameters in multiple components to ensure uniformity in handling bank data.
- Enhanced the user experience by ensuring consistent behavior when selecting banks across different views.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->