---
decision_id: -H5-2e469d5c-bug_fix
source_repo: 无锡锡山业主决策H5
commit_sha: 2e469d5c929b6daf1a7c0f3dd3cfd4370f2ab1e8
created: 2026-03-12
dedup_key: bug_fix:1c8126301c027468
memory_type: bug_fix
---

# fix: 修复金额计算精度问题



将金额累加结果使用toFixed(2)保留两位小数，避免浮点数计算精度问题

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->