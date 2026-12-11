---
decision_id: -C/zhi2-mobile-shimin-1ffe880b-bug_root_cause
source_repo: 苏住房C/zhi2-mobile-shimin
commit_sha: 1ffe880b2a7bf1d1db897736dd600f52b6e2925e
created: 2026-08-26
dedup_key: bug_root_cause:865033fadbb81c40
memory_type: bug_root_cause
changed_files: scripts/relocate-z-paging.mjs
---

# 功能：增强 z-paging 子包迁移 process for subpackages



- Added a new function to patch vendor requires in subpackage directories to point to the main package's vendor file.
- Refactored the relocation logic to streamline the copying of z-paging components and ensure proper patching of dependencies.
- Improved logging for better visibility during the relocation process.
- Updated conditions to handle cases where no main z-paging is found more gracefully.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->