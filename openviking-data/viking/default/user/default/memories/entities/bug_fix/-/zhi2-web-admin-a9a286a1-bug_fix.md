---
decision_id: -/zhi2-web-admin-a9a286a1-bug_fix
source_repo: 江阴公共收益/zhi2-web-admin
commit_sha: a9a286a1403643a87070b11391e55cfa520605ee
created: 2026-02-26
dedup_key: bug_fix:9ac315dd62225dca
memory_type: bug_fix
---

# fix(平台配置): 修复行政区划选择组件并优化地图配置



- 将zs-region-select替换为location-cascader组件以支持更灵活的行政区划选择
- 添加checkStrictly属性允许任意级别选择
- 调整地图相关属性格式并添加禁用状态控制

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->