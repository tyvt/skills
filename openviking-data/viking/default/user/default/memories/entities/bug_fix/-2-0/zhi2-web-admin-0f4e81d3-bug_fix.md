---
decision_id: -2-0/zhi2-web-admin-0f4e81d3-bug_fix
source_repo: 产品2.0/zhi2-web-admin
commit_sha: 0f4e81d328d322034f5d04502bf382496f0e2f5f
created: 2026-11-04
dedup_key: bug_fix:22d1fb0ed48c5321
memory_type: bug_fix
---

# feat(statisticsMap): 按苏住房G需求同步公共收益可视化大屏更新



移植苏住房G statisticsMap 及 statisticsMapDetail 的后续改进：
- 地图行政区划数据加载失败修复、平台区划根节点/街道层级联动
- 经营资产页签渲染改造（menu 驱动、markerProjectId 解析）
- 地图图层/缩放/标记与覆盖物管理增强
- 移除资产租赁(assetLease)相关引用

任务: 禅道#2217 泰兴物管公共收益可视化大屏

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->