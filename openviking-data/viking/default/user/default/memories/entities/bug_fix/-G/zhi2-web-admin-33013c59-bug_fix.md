---
decision_id: -G/zhi2-web-admin-33013c59-bug_fix
source_repo: 泰兴G/zhi2-web-admin
commit_sha: 33013c5965563bf1a0e42f060122136a528c5a6f
created: 2026-01-30
dedup_key: bug_fix:604a44d925a7dae3
memory_type: bug_fix
---

# fix(zs-search-form): 添加表单项变化监听以实时更新表单



当表单项(formItems)发生变化时，通过watch深度监听并调用getForm方法，确保表单能及时响应数据变化

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->