---
decision_id: -G-499cfd7c-bug_fix
source_repo: 昆山G
commit_sha: 499cfd7c4ff1d6f60c958e192b49721a1fac4688
created: 2026-02-02
dedup_key: bug_fix:a67c1d4a735ef983
memory_type: bug_fix
---

# fix: 修复共享表格初始化条件判断问题



移除冗余的initTable方法，并在两个详情页中增加对shareFlag的条件判断，确保只有在共享标志为true时才初始化表格

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->