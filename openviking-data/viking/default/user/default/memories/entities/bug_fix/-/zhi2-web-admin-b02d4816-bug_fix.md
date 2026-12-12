---
decision_id: -/zhi2-web-admin-b02d4816-bug_fix
source_repo: 园区公共收益/zhi2-web-admin
commit_sha: b02d4816378499e9d16797593af7ebecd74328bd
created: 2026-07-01
dedup_key: bug_fix:dfe6c11ca4ddef02
memory_type: bug_fix
---

# Add TodoTaskTitle component for enhanced task title display



- Introduced a new TodoTaskTitle component to parse and display task titles with support for rejected prefixes.
- Updated zs-table-column to include TodoTaskTitle for rendering specific task titles.
- Modified home view to utilize TodoTaskTitle for improved title presentation, replacing direct text display.
- Enhanced todoTask utility functions to handle title parsing and prefix stripping for better compatibility.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->