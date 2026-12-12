---
decision_id: -/zhi2-web-admin-d8e31665-bug_fix
source_repo: 江阴公共收益/zhi2-web-admin
commit_sha: d8e316657a62af5ab8ada79ba825c478cf9725d3
created: 2026-02-26
dedup_key: bug_fix:121bb3568290dff0
memory_type: bug_fix
---

# fix: 修复keep-alive缓存页面金额字段显示为0的问题



- v-money指令优化值获取优先级，优先从$attrs.value获取最新值
- detailMixins添加activated钩子，缓存页面重新激活时自动刷新数据

feat(maintenance): 维修资金模块优化

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->