---
decision_id: -G/zhi2-web-admin-88eac648-bug_fix
source_repo: 无锡市区G/zhi2-web-admin
commit_sha: 88eac64809a89ed1ad0f61e4f518feca030c4a4c
created: 2025-11-25
dedup_key: bug_fix:73fc36a53a6b4555
memory_type: bug_fix
---

# fix(TagsView): 修复affix标签过滤逻辑遗漏index路径的问题



添加对路径为"index"的路由判断，确保其与带有affix meta的路由一起被过滤并标记为affix标签

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->