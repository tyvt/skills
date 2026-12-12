---
decision_id: -G/zhi2-web-admin-476d3b00-bug_fix
source_repo: 苏住房G/zhi2-web-admin
commit_sha: 476d3b005e3d507d3f9767e7fb56b4c56471497c
created: 2026-09-28
dedup_key: bug_fix:55a779de3dba9ba3
memory_type: bug_fix
---

# fix(rectificationNotice): update bizState initialization to undefined



- Changed the initialization of bizState from '2' to undefined in the rectificationNotice component.
- This adjustment ensures that the state is correctly set to its default value, improving the component's reliability.

This fix enhances the clarity of the component's state management.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->