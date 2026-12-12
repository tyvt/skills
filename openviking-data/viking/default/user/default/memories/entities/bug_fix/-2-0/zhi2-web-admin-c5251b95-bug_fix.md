---
decision_id: -2-0/zhi2-web-admin-c5251b95-bug_fix
source_repo: 产品2.0/zhi2-web-admin
commit_sha: c5251b95c588343bd4c1b2ce0d83ce343df03aee
created: 2026-01-20
dedup_key: bug_fix:aa0235a23169640e
memory_type: bug_fix
---

# refactor(views): 重构表单布局和样式，优化表格汇总显示



重构多个视图的表单布局，统一使用el-row和el-col进行栅格布局，并添加统一的detail-from-container类名
调整表格汇总信息的显示位置和样式，统一使用border和padding样式
修复OwnerAddDialog和AddDialog组件中的布局问题，优化表单字段排列
统一文本汇总信息的样式，添加边框和间距

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->