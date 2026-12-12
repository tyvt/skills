---
decision_id: -G/zhi1-web-admin-119897d9-bug_fix
source_repo: 太仓G/zhi1-web-admin
commit_sha: 119897d9f0ad837789e45c515566c20d48968115
created: 2026-08-14
dedup_key: bug_fix:3b0e057375dcbdfe
memory_type: bug_fix
---

# fix(publicity): 重新公示时保留公示天数参数



重新公示操作不应清空 publicityDays，避免新增接口缺少必填参数导致系统异常。

Co-authored-by: Cursor <cursoragent@cursor.com>

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->