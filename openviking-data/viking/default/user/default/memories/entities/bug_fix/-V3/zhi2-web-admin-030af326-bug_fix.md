---
decision_id: -V3/zhi2-web-admin-030af326-bug_fix
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: 030af326a3efad63f303411c6d295d47ff94363d
created: 2026-09-17
dedup_key: bug_fix:8e9d5ab84d355f6b
memory_type: bug_fix
---

# fix: improve dialog open handling and update labels in cashsale components



- Enhanced the zs-dialog component to properly trigger open events when visible.
- Removed the unused @opened listener from the zs-select-dialog component.
- Updated label for the application code in cashsaleListMixin to clarify its purpose.
- Adjusted the permit number property in cashsaleListMixin for consistency in data handling.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->