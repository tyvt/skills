---
audit_status: invalid
last_checked: 2026-11-28T07:16:49+08:00
verdict_note: 记忆称 4 个 DecisionResult.vue 均在 pages_vote 分包且 pages_owner 下无副本；实机核对苏住房C：4 个文件全部位于 pages_owner/(decision|elect)/ 下，pages_vote 不存在该组件。描述与现状证据直接矛盾。
---
# 投票表决DecisionResult.vue文件位置
苏住房C小程序（zhi2-mobile-shimin）中DecisionResult.vue共4个，均位于pages_vote分包，不存在pages_owner下副本。

## 文件清单
- d:/repository/苏住房C/zhi2-mobile-shimin/src/pages_vote/elect/DecisionResult.vue
- d:/repository/苏住房C/zhi2-mobile-shimin/src/pages_vote/decision/common/DecisionResult.vue
- d:/repository/苏住房C/zhi2-mobile-shimin/src/pages_vote/decision/optional/DecisionResult.vue
- d:/repository/苏住房C/zhi2-mobile-shimin/src/pages_vote/decision/sort/DecisionResult.vue

## 路由注册
- 在pages.json中注册为pages_vote子包路由（root: pages_vote）

## 验证与归属
- 验证证据：extracted source=cursor project=苏住房C
- 来源会话ID：8beda612-b3d4-49c5-a91a-d11ab5dc10bc
- 代码基线：none

<!-- MEMORY_FIELDS
{
  "category": "su_housing_c_tech",
  "name": "decisionresult_vue_locations",
  "source_extraction_id": "e4499bd152024ddfb3f1405d312e4576",
  "version": 1,
  "memory_type": "entities"
}
-->