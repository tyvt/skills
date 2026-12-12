---
decision_id: -2-0/zhi2-web-admin-56ffada1-bug_fix
source_repo: 产品2.0/zhi2-web-admin
commit_sha: 56ffada12735c0cfa29bc7b57661a37928aa91c9
created: 2026-01-16
dedup_key: bug_fix:ab7d49777ba8e91c
memory_type: bug_fix
---

# fix(property): 修复设施表格中zs-select-column的条件渲染逻辑



合并重复的v-if条件判断，避免潜在渲染冲突

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->