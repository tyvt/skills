---
decision_id: -/zhi2-web-admin-8efea56a-config
source_repo: 园区公共收益/zhi2-web-admin
commit_sha: 8efea56aaa381fc0788b7c2c3ee0755eaab61bef
created: 2026-01-13
dedup_key: config:b8b5b21c78000e4e
memory_type: config
---

# refactor(HeadTitle): 重构标题组件以支持动态数据配置



将HeadTitle组件从slot方式重构为props传入list数组的方式，支持动态配置标题信息
在各详情页中统一使用headTitleList计算属性来配置标题数据

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->