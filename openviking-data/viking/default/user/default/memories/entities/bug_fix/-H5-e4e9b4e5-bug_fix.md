---
decision_id: -H5-e4e9b4e5-bug_fix
source_repo: 无锡锡山业主决策H5
commit_sha: e4e9b4e5efafb51a0bcaf1a52a38fba104f373fc
created: 2026-01-06
dedup_key: bug_fix:1203a790c91921bf
memory_type: bug_fix
---

# fix(用户存储): 修复用户名显示逻辑，优先使用nickname字段



当用户数据中nickname字段不存在时，使用username字段作为回退方案，确保用户名始终能正确显示

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->