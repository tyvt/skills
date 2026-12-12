---
decision_id: -/zhi2-web-admin-54cdb346-bug_fix
source_repo: 淮安物管/zhi2-web-admin
commit_sha: 54cdb34691ebf9e23e94ce6c9bccaf9b660947bd
created: 2026-01-29
dedup_key: bug_fix:43da276426a84388
memory_type: bug_fix
---

# fix(核定信息弹窗): 调整弹窗宽度和表单布局，支持输入类型3的显示



根据indicatorData.inputType动态调整弹窗宽度
修改表单label宽度为auto，优化布局
添加inputType为3时的输入框显示逻辑
重置弹窗时清空inputText字段

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->