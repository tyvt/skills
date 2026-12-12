---
decision_id: -G/zhi2-web-admin-7b5a6c38-bug_fix
source_repo: 无锡市区G/zhi2-web-admin
commit_sha: 7b5a6c3832a4921b0d24550c86fe0117e4654c7e
created: 2026-05-25
dedup_key: bug_fix:752de05bb645f70a
memory_type: bug_fix
---

# refactor(zs-table): improve data handling and layout calculations



- Replaced the layout adjustment logic in the data watcher with methods for calculating table height, observing table resize, and syncing fixed column offsets.
- Updated data length retrieval to use the tableData property for more accurate height calculations.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->