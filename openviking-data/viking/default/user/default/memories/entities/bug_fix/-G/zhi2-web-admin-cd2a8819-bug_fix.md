---
decision_id: -G/zhi2-web-admin-cd2a8819-bug_fix
source_repo: 苏住房G/zhi2-web-admin
commit_sha: cd2a881981e144a7bfb8a50b8bef0b6ad91812ec
created: 2026-10-29
dedup_key: bug_fix:993dfb0be678fb21
memory_type: bug_fix
---

# fix(flood): 合并远程分支，统一检查单 stage/subject 传参



解决 index.js、CheckPage、inspection/detail 与远程的 12 处冲突，保留 props/query 的 inspectionStage 与 subject，移除已废弃的 inspectionType 映射。

Co-authored-by: Cursor <cursoragent@cursor.com>

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->