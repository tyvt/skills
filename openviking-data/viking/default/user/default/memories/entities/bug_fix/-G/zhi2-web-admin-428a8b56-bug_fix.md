---
decision_id: -G/zhi2-web-admin-428a8b56-bug_fix
source_repo: 苏住房G/zhi2-web-admin
commit_sha: 428a8b566f187f64fdd8aca1f39d415c9fc65f6a
created: 2026-08-24
dedup_key: bug_fix:8f4cdacf2b54d0df
memory_type: bug_fix
---

# fix(regionBankAuth): enhance enable status handling in handleEnableChange method



- Updated handleEnableChange to correctly determine previous status based on the new enableStatus value.
- Added validation to prevent enabling or disabling for unregistered entries, with appropriate warning messages.
- Ensured permission checks are in place before updating the enable status.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->