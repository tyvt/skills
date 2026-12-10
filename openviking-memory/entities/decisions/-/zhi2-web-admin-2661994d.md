---
decision_id: -/zhi2-web-admin-2661994d
source_repo: 宜兴公共收益/zhi2-web-admin
commit_sha: 2661994db7d4392b4c4bb319df6e001981f78072
created: 2026-11-05
dedup_key: d8853b8fe282ae8d
---

# fix(dashboard): 宜兴物业管理大屏地图改为宜兴地图(bug5847第3条)

决策背景：命中决策信号 改为。

- getList 默认 regionCode 由 3208(淮安) 改为 320282(宜兴)
- 大屏地图由淮安静态图 map-img 改为 echarts 渲染宜兴 SVG 地图(yixing.svg)
- 移除 componentMap 中淮安各区县硬编码区域清单
- 宜兴为单区域无下级区县, 点击地图不再进入空的下钻详情

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->