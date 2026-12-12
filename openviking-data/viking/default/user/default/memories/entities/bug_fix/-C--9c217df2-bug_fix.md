---
decision_id: -C--9c217df2-bug_fix
source_repo: 苏住房防汛C端
commit_sha: 9c217df2b51f09fbf31f5ad3e4da3cea9218dd6c
created: 2026-11-10
dedup_key: bug_fix:130b1c9dd592376f
memory_type: bug_fix
---

# fix(flood): 历史记录改走真实数据，修复汛前检查提交后不显示



远程构建仍开着静态对照页，历史记录被写死的 14/12 演示数据替换，提交结果不会进列表。remote 模式下关掉该页面。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->